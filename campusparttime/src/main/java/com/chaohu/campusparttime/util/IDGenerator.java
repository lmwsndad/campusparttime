package com.chaohu.campusparttime.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class IDGenerator {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmssSSS");
    private static final SecureRandom secureRandom = new SecureRandom();
    private static final AtomicInteger sequence = new AtomicInteger(0);

    public static synchronized Long generateId() {
        try {
            // 时间戳部分 (17位)
            String timestamp = dateFormat.format(new Date());

            // 随机数部分 (3位)
            int randomNum = secureRandom.nextInt(1000);
            String randomPart = String.format("%03d", randomNum);

            // 序列号部分 (3位)
            int seq = sequence.getAndIncrement() % 1000;
            String seqPart = String.format("%03d", seq);

            // 组合成23位数字
            String idStr = timestamp + randomPart + seqPart;

            return Long.parseLong(idStr);
        } catch (Exception e) {
            // 备用方案
            return System.currentTimeMillis() * 1000 + secureRandom.nextInt(1000);
        }
    }
}