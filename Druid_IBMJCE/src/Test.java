import com.alibaba.druid.filter.config.ConfigTools;
import com.alibaba.druid.util.DruidPasswordCallback;

public class Test extends DruidPasswordCallback{
    public static void main(String[] args) throws Exception{
        String publickey = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAIn25GITmS8dL8Hp8CL/NdxHGqy9Xt+/vzAA4l+CSSlyag75ApLqjiC3cijLXWqGqI3eI3qJC4c09bkG9iU9j8ECAwEAAQ==";
        //String publickey = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKHGwq7q2RmwuRgKxBypQHw0mYu4BQZ3eMsTrdK8E6igRcxsobUC7uT0SoxIjl1WveWniCASejoQtn/BY6hVKWsCAwEAAQ==";
        String passowrd = "NTYPtPcw6bFtqUiFevFncCmrG/E1r7+uaEQmfCQaBEXOKgn3AREZSOdhaLxTm3MthvveiY28LZu3pQz1bAl14g==";
        String pwd = ConfigTools.decrypt(publickey, passowrd);
        System.out.println(pwd);
    }

}
