package session02_bai3.ptit_cntt1_it211_session02_bai3;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PtitCntt1It211Session02Bai3Application {

    public static void main(String[] args) {
        SpringApplication.run(PtitCntt1It211Session02Bai3Application.class, args);
    }

    public static XmlMapper xmlMapper(){
        return new XmlMapper();
    }

}
