package utilsFolder;

import com.fasterxml.jackson.databind.ObjectMapper;
import userDetailsClass.userData;
import userDetailsClass.userData;

import java.io.IOException;
import java.io.InputStream;

public class getUserDataFromJsonFile {

    public static userData getUserData() {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream is = getUserDataFromJsonFile.class
                    .getClassLoader()
                    .getResourceAsStream("testData/userData.json");

            if (is == null) {
                throw new RuntimeException("json file not found: testData/userData.json");
            }

            return mapper.readValue(is, userData.class);

        } catch (IOException e) {
            throw new RuntimeException("Error reading json file", e);
        }
    }
}