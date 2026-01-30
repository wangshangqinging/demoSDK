package com.hanma.jingdong0313.utils;

import java.util.Random;

/**
 * 实现创建订单生成订单号生成随机订单
 *
 **/
public class KeyUtil {
    /**
     * NOTE：
     *     1.生成唯一的主键
     *     2.格式：时间+随机数,可以保证一定的随机性
     *     3.synchronized 防止高并发的同一时间生成订单，保证单节点内的并发安全
     *     Random 是线程不安全的，高并发下可能生成重复随机数；
     *     优化方案是用ThreadLocalRandom（线程隔离的随机数生成器），或直接用原子类自增（AtomicInteger）替代随机数。
     *
     */
    public static synchronized String getUniqueKey(){
        Random random = new Random();
        Integer number = random.nextInt(900000) + 100000;
        return System.currentTimeMillis() + String.valueOf(number);
    }

//NOTE 进阶优化（秒杀 / 超高并发场景）：
//    用雪花算法（SnowFlake） 替代时间戳 + 随机数：
//    雪花算法生成 64 位 ID，包含 “时间戳 + 数据中心 ID + 机器 ID + 序列号”，天然保证多节点下的唯一性和有序性，也是电商项目（如京东、淘宝）的主流方案；
//    1.有序性：雪花算法的核心还是时间戳，所以订单号仍按时间递增；
//    2.唯一性：数据中心 ID + 机器 ID 区分节点，序列号保证同一节点同一毫秒内生成的 ID 不重复。
//    总结：（1）单节点用 “时间戳 + 随机数 + synchronized” 就能满足需求；
//         （2）多节点部署时，要么加 “节点标识”，要么直接用雪花算法，既保证唯一性，又不丢失有序性。”
}
