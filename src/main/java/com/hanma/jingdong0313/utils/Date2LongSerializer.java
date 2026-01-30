package com.hanma.jingdong0313.utils;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.util.Date;
/**
 * 买家订单返回创建时间和更新时间的时间戳格式工具类
 *
 * */
public class Date2LongSerializer extends JsonSerializer<Date> {
    @Override
    public void serialize(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider){
        try {
            jsonGenerator.writeNumber( date.getTime() / 1000);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
