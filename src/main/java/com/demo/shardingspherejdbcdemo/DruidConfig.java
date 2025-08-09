package com.demo.shardingspherejdbcdemo;

import com.alibaba.druid.pool.DruidDataSource;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.shardingsphere.driver.api.yaml.YamlShardingSphereDataSourceFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;

import javax.sql.DataSource;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;

@Configuration
public class DruidConfig {

    @Value("${spring.datasource.url}")
    private String jdbcUrl;

    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Bean
    @Primary
    public DataSource shardinDataSource(DataSource dataSource) throws IOException, SQLException {

        HashMap<String, DataSource> map = new HashMap<>();
        map.put("ds_0", dataSource);

        File file = new ClassPathResource("shardingsphere.yml").getFile();
        // ShardingSphereDataSourceFactory.createDataSource();
        DataSource source = YamlShardingSphereDataSourceFactory.createDataSource(map, file);
        return source;
    }

    // @Bean
    // public DataSource hikariDataSource() {
    //     HikariDataSource dataSource = new HikariDataSource();
    //     dataSource.setJdbcUrl(jdbcUrl);
    //     dataSource.setDriverClassName(driverClassName);
    //     dataSource.setUsername(username);
    //     dataSource.setPassword(password);
    //     return dataSource;
    // }

    @Bean
    public DataSource druidDataSource() throws IOException, SQLException {
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setUrl(jdbcUrl);
        dataSource.setDriverClassName(driverClassName);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        // 你可以添加其他配置
        dataSource.setInitialSize(5);
        dataSource.setMinIdle(5);
        dataSource.setMaxActive(20);
        dataSource.setMaxWait(60000);
        dataSource.setValidationQuery("SELECT 1");
        dataSource.setTestOnBorrow(false);
        dataSource.setTestWhileIdle(true);
        dataSource.setTimeBetweenEvictionRunsMillis(60000);

        return dataSource;
    }
}
