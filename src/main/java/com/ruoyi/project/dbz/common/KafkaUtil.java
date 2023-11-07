package com.ruoyi.project.dbz.common;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.DescribeClusterResult;
import org.apache.kafka.clients.admin.KafkaAdminClient;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.apache.kafka.common.KafkaFuture;

import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ExecutionException;

public class KafkaUtil {
    public static boolean test() throws ExecutionException, InterruptedException {
        Properties pro = new Properties();
        pro.put("bootstrap.servers", "localhost:9092");
        pro.put("retries", 0);
        //KafkaUtils.getTopicNames(zkAddress)
        AdminClient adminClient = KafkaAdminClient.create(pro);
        ListTopicsResult result = adminClient.listTopics();
        KafkaFuture<Set<String>> set = result.names();
        System.out.println(set.get());
        adminClient.close();
        return true;
    }

    public static void main(String[] args) {
        try {
            test();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
