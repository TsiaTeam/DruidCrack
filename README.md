# DruidCrack

## 简介

Druid数据连接池字符串解密，默认public key为：
```
MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKHGwq7q2RmwuRgKxBypQHw0mYu4BQZ3eMsTrdK8E6igRcxsobUC7uT0SoxIjl1WveWniCASejoQtn/BY6hVKWsCAwEAAQ==
```

如不是默认密钥，则public key 会写在配置文件中

## 使用

> 正常情况

参考https://github.com/rabbitmask/DruidCrack

利用druidcrack-1.0-SNAPSHOT.jar即可解密

<img width="560" alt="image" src="https://user-images.githubusercontent.com/19258899/173017656-3f97f0d3-e95c-4dbf-a578-7c2bc71cc5cb.png">

> 特殊情况

项目中遇到druid二开的情况，调用官方项目druid解密，报错缺失依赖，显示如下：

![image](https://user-images.githubusercontent.com/19258899/173017933-298554c1-ad16-4d24-b280-d2d6d15cd402.png)


经分析，与官方项目区别如下：

![image](https://user-images.githubusercontent.com/19258899/173018356-cecc7c67-7c16-4f02-b897-eeeddecffb5d.png)

搜索缺失jar ：http://ivy.anteil.com/ibm/ibmpkcs/9.1/jars/

添加至项目依赖，即可成功解密，解密java代码在：Druid_IBMJCE/

<img width="1569" alt="image" src="https://user-images.githubusercontent.com/19258899/173018822-69da4641-3d10-4889-b79c-3fe275fb3345.png">



