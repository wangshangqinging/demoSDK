package com.hanma.jingdong0313.utils;

/**
 * 雪花算法工具类（适配电商订单号生成）
 */
public class SnowFlakeUtil {
    // ====================== 配置项（可根据项目调整） ======================
    /** 起始时间戳（自定义，比如项目上线时间，减少ID长度） */
    private final static long START_TIMESTAMP = 1704067200000L; // 2024-01-01 00:00:00
    /** 数据中心ID的位数（5位，最大31） */
    private final static long DATA_CENTER_BIT = 5;
    /** 机器ID的位数（5位，最大31） */
    private final static long MACHINE_BIT = 5;
    /** 序列号的位数（12位，最大4095） */
    private final static long SEQUENCE_BIT = 12;

    // ====================== 计算最大值 ======================
    private final static long MAX_DATA_CENTER_NUM = ~(-1L << DATA_CENTER_BIT); // 31
    private final static long MAX_MACHINE_NUM = ~(-1L << MACHINE_BIT); // 31
    private final static long MAX_SEQUENCE = ~(-1L << SEQUENCE_BIT); // 4095

    // ====================== 位移计算 ======================
    private final static long MACHINE_LEFT = SEQUENCE_BIT; // 12
    private final static long DATA_CENTER_LEFT = SEQUENCE_BIT + MACHINE_BIT; // 17
    private final static long TIMESTAMP_LEFT = DATA_CENTER_LEFT + DATA_CENTER_BIT; // 22

    // ====================== 实例变量（每个服务器唯一） ======================
    private long dataCenterId; // 数据中心ID（配置0-31）
    private long machineId; // 机器ID（配置0-31）
    private long sequence = 0L; // 序列号，每次生成ID+1，毫秒内重置为0
    private long lastTimestamp = -1L; // 上一次生成ID的时间戳

    // ====================== 构造方法（初始化数据中心+机器ID） ======================
    public SnowFlakeUtil(long dataCenterId, long machineId) {
        // 校验数据中心ID和机器ID是否超出范围
        if (dataCenterId > MAX_DATA_CENTER_NUM || dataCenterId < 0) {
            throw new IllegalArgumentException("数据中心ID不能超过31或小于0");
        }
        if (machineId > MAX_MACHINE_NUM || machineId < 0) {
            throw new IllegalArgumentException("机器ID不能超过31或小于0");
        }
        this.dataCenterId = dataCenterId;
        this.machineId = machineId;
    }

    // ====================== 核心方法：生成雪花ID ======================
    public synchronized long nextId() {
        // 1. 获取当前时间戳（毫秒）
        long currentTimestamp = getCurrentTimestamp();

        // 2. 校验时间：如果当前时间 < 上一次生成ID的时间，说明时钟回拨，抛异常（避免ID重复）
        if (currentTimestamp < lastTimestamp) {
            throw new RuntimeException("系统时钟回拨，拒绝生成ID！");
        }

        // 3. 同一毫秒内，序列号自增；不同毫秒，序列号重置为0
        if (currentTimestamp == lastTimestamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            // 同一毫秒内序列号满了（4095），等待下一个毫秒
            if (sequence == 0L) {
                currentTimestamp = waitNextMillis(currentTimestamp);
            }
        } else {
            sequence = 0L; // 不同毫秒，序列号重置
        }

        // 4. 更新上一次生成ID的时间戳
        lastTimestamp = currentTimestamp;

        // 5. 拼接64位ID（核心逻辑）
        return (currentTimestamp - START_TIMESTAMP) << TIMESTAMP_LEFT // 时间戳部分
                | dataCenterId << DATA_CENTER_LEFT // 数据中心ID部分
                | machineId << MACHINE_LEFT // 机器ID部分
                | sequence; // 序列号部分
    }

    // ====================== 辅助方法：获取当前时间戳 ======================
    private long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }

    // ====================== 辅助方法：等待下一个毫秒 ======================
    private long waitNextMillis(long currentTimestamp) {
        while (currentTimestamp == lastTimestamp) {
            currentTimestamp = getCurrentTimestamp();
        }
        return currentTimestamp;
    }

    // ====================== 测试：生成订单号 ======================
    public static void main(String[] args) {
        // 初始化：数据中心ID=1，机器ID=1（不同服务器配置不同ID，比如节点2配dataCenterId=1, machineId=2）
        SnowFlakeUtil snowFlake = new SnowFlakeUtil(1, 1);

        // 生成10个订单号测试
        for (int i = 0; i < 10; i++) {
            long orderId = snowFlake.nextId();
            System.out.println("生成的订单号：" + orderId);
            // 转成字符串（前端展示/存储用）
            System.out.println("订单号（字符串）：" + String.valueOf(orderId));
        }
    }
}
