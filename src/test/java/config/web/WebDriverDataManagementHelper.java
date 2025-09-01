package config.web;

import com.github.javafaker.Faker;
import lombok.extern.java.Log;
import org.apache.commons.lang3.StringUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.SkipException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import static config.web.WebDriverFactory.getCurrentPath;

@Log
public class WebDriverDataManagementHelper {

    private static final String FORMAT_DATE = "yyyy-MM-dd'T'HH:mm:ss";
    Faker faker = new Faker();
    public JSONObject testData = setTestData();


    public JSONObject setTestData() {
        JSONObject data = new JSONObject();
        data.put("uuid", UUID.randomUUID());
        data.put("uuid2", UUID.randomUUID());
        data.put("randomNumber", createRandomNumber());
        data.put("today", getTodayDate());
        data.put("lastYear", addDaysToDate("today", -365));
        data.put("quote", faker.backToTheFuture().quote());
        data.put("name", faker.backToTheFuture().character());

        JSONObject externalData = initExternalTestData();
        if(!externalData.isEmpty()){
            data.putAll(externalData);
        }
        return data;
    }

    public JSONObject getRawTestData(){
        return testData.isEmpty() ? null : testData;
    }

    public String getTestData(String key){
        String value = testData.containsKey(key) ? testData.get(key).toString() : null;
        if (StringUtils.isEmpty(value)) {
            log.info(String.format("Selected key %s is not in saved test data", key));
        }
        return value;
    }

    public void saveInTestData(String key, String value) {
        if (StringUtils.isNotEmpty(key)) {
            if (testData.containsKey(key)) {
                testData.replace(key, value);
            } else {
                testData.put(key, value);
            }
            log.info("Test Data updated: " + testData);
        } else {
            log.info("testData data: value was empty");
        }
    }

    public static String createRandomNumber() {
        long randomNumber = (long) Math.floor(Math.random() * 9000000000000L) + 1000000000000L;
        return String.valueOf(randomNumber);
    }

    public static String getTodayDate() {
        Date currentDate = new Date();
        SimpleDateFormat format = new SimpleDateFormat(FORMAT_DATE);

        String today = new SimpleDateFormat(FORMAT_DATE).format(Calendar.getInstance().getTime());
        Calendar c = Calendar.getInstance();

        try {
            c.setTime(format.parse(today));
            currentDate = c.getTime();
        } catch (Exception e) {
            log.info("Error converting dates");
        }
        return format.format(currentDate);
    }

    public static String addDaysToDate(String startDate, int daysToAdd) {
        Date currentDatePlusDays = new Date();
        SimpleDateFormat format = new SimpleDateFormat(FORMAT_DATE);

        if (StringUtils.equalsIgnoreCase(startDate, "today")) {
            startDate = new SimpleDateFormat(FORMAT_DATE).format(Calendar.getInstance().getTime());
        } else {
            startDate =
                    String.valueOf(LocalDate.parse(startDate, DateTimeFormatter.ofPattern("uuuu-MM-dd")))
                            .concat("T16:00:00");
        }

        Calendar c = Calendar.getInstance();
        try {
            c.setTime(format.parse(startDate));
            c.add(Calendar.DAY_OF_MONTH, daysToAdd);
            currentDatePlusDays = c.getTime();
        } catch (java.text.ParseException e) {
            log.info("Error converting dates");
        }
        return format.format(currentDatePlusDays);
    }

    private JSONObject initExternalTestData() {
        String bodyPath;
        JSONObject jsonData = null;
        try {
            bodyPath = new String(Files.readAllBytes(Paths.get(getCurrentPath()
                            + "/src/test/resources/data/externalData.json")));
        } catch (IOException | NullPointerException e) {
            throw new SkipException("check configProperties or path variable " + e.getMessage());
        }

        if (StringUtils.isNotEmpty(bodyPath)) {
            try {
                JSONParser parser = new JSONParser();
                jsonData = (JSONObject) parser.parse(bodyPath);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        } else {
            log.info("data.json is empty");
        }

        return jsonData;
    }

    public JSONObject getUsersBundle(){
        JSONObject rawData = getRawTestData();
        return rawData.containsKey("users") ? (JSONObject) rawData.get("users") : null;
    }
    public JSONObject getHappyBundle(){
        JSONObject rawData = getRawTestData();
        return rawData.containsKey("HappyPath") ? (JSONObject) rawData.get("HappyPath") : null;
    }

    public JSONObject getUserDataFromExternal(String user){
        JSONObject usersBundle = getUsersBundle();
        return usersBundle.containsKey(user) ? (JSONObject) usersBundle.get(user) : null;
    }
    // Se obtienene las credenciales del rol EVI en el archivo .jason
    public JSONObject EviUserCredentials() {
        JSONObject usersBundle = getUsersBundle();
        if(usersBundle.isEmpty()){
            throw new SkipException("There is not users in test data");
        }

        JSONObject userdata = null;
        try {
            for (Object rawUser : usersBundle.values()) {
                JSONObject rawUserJson = (JSONObject) rawUser;
                if(rawUserJson.containsKey("status") &&
                        StringUtils.equals("active", rawUserJson.get("status").toString())
                    &&rawUserJson.containsKey("role")&&
                        StringUtils.equals("EVI", rawUserJson.get("role").toString())){
                    userdata = rawUserJson;
                    break;
                }
            }

            if(userdata==null){
                throw new SkipException("No active users");
            }

        } catch (NullPointerException e) {
            throw new SkipException("Issue retrieving user " + e.getMessage());
        }
        return userdata;

    }
    public JSONObject EsacUserCredentials() {
        JSONObject usersBundle = getUsersBundle();
        if(usersBundle.isEmpty()){
            throw new SkipException("There is not users in test data");
        }

        JSONObject userdata = null;
        try {
            for (Object rawUser : usersBundle.values()) {
                JSONObject rawUserJson = (JSONObject) rawUser;
                if(rawUserJson.containsKey("status") &&
                        StringUtils.equals("active", rawUserJson.get("status").toString())
                        &&rawUserJson.containsKey("role")&&
                        StringUtils.equals("ESAC", rawUserJson.get("role").toString())){
                    userdata = rawUserJson;
                    break;
                }
            }

            if(userdata==null){
                throw new SkipException("No active users");
            }

        } catch (NullPointerException e) {
            throw new SkipException("Issue retrieving user " + e.getMessage());
        }
        return userdata;
    }
    public JSONObject CordinadorEVICredentials() {
        JSONObject usersBundle = getUsersBundle();
        if(usersBundle.isEmpty()){
            throw new SkipException("There is not users in test data");
        }

        JSONObject userdata = null;
        try {
            for (Object rawUser : usersBundle.values()) {
                JSONObject rawUserJson = (JSONObject) rawUser;
                if(rawUserJson.containsKey("status") &&
                        StringUtils.equals("active", rawUserJson.get("status").toString())
                        &&rawUserJson.containsKey("role")&&
                        StringUtils.equals("Cordinador", rawUserJson.get("role").toString())){
                    userdata = rawUserJson;
                    break;
                }
            }

            if(userdata==null){
                throw new SkipException("No active users");
            }

        } catch (NullPointerException e) {
            throw new SkipException("Issue retrieving user " + e.getMessage());
        }
        return userdata;
    }




    public String obtenerFolioDeFlujo() {
        JSONObject HappyBundle = getHappyBundle();
        if (HappyBundle == null || HappyBundle.isEmpty()) {
            throw new SkipException("No hay usuarios disponibles en el archivo JSON");
        }

        JSONObject flujoUser = (JSONObject) HappyBundle.get("datos");

        if (flujoUser == null || !flujoUser.containsKey("Folio")) {
            throw new SkipException("'datos' no contiene un campo 'Folio'");
        }

        return flujoUser.get("Folio").toString();
    }
    public String aceptaparciales() {
        JSONObject HappyBundle = getHappyBundle();
        if (HappyBundle == null || HappyBundle.isEmpty()) {
            throw new SkipException("No hay usuarios disponibles en el archivo JSON");
        }

        JSONObject flujoUser = (JSONObject) HappyBundle.get("datos");

        if (flujoUser == null || !flujoUser.containsKey("parciales")) {
            throw new SkipException("'datos' no contiene un campo 'parciales'");
        }

        return flujoUser.get("parciales").toString();
    }
    public String ruta() {
        JSONObject HappyBundle = getHappyBundle();
        if (HappyBundle == null || HappyBundle.isEmpty()) {
            throw new SkipException("No hay usuarios disponibles en el archivo JSON");
        }

        JSONObject flujoUser = (JSONObject) HappyBundle.get("datos");

        if (flujoUser == null || !flujoUser.containsKey("ruta")) {
            throw new SkipException("'datos' no contiene un campo 'ruta'");
        }

        return flujoUser.get("ruta").toString();
    }
    public List<String> obtenerListaFolios() {
        JSONObject happyBundle = getHappyBundle(); // Este método debe leer el JSON principal

        if (happyBundle == null || happyBundle.isEmpty()) {
            throw new SkipException("No hay datos disponibles en el archivo JSON");
        }

        JSONObject foliosObject = (JSONObject) happyBundle.get("folios");

        if (foliosObject == null || foliosObject.isEmpty()) {
            throw new SkipException("No hay folios disponibles en el archivo JSON");
        }

        List<String> listaFolios = new ArrayList<>();

        for (Object key : foliosObject.keySet()) {
            Object valor = foliosObject.get(key);
            if (valor != null) {
                listaFolios.add(valor.toString());
            }
        }

        return listaFolios;
    }
    public String stock() {
        JSONObject HappyBundle = getHappyBundle();
        if (HappyBundle == null || HappyBundle.isEmpty()) {
            throw new SkipException("No hay usuarios disponibles en el archivo JSON");
        }

        JSONObject flujoUser = (JSONObject) HappyBundle.get("Pstock");

        if (flujoUser == null || !flujoUser.containsKey("stock1")) {
            throw new SkipException(" no contiene un campo 'stock1'");
        }

        return flujoUser.get("stock1").toString();
    }



    public JSONObject HappyPathData() {
        JSONObject HappyBundle = getHappyBundle();
        if(HappyBundle.isEmpty()){
            throw new SkipException("There is not users in test data");
        }
        JSONObject userdata = null;
        try {
            for (Object rawUser : HappyBundle.values()) {
                JSONObject rawUserJson = (JSONObject) rawUser;
                if(rawUserJson.containsKey("status") &&
                        StringUtils.equals("active", rawUserJson.get("status").toString())
                        &&rawUserJson.containsKey("role")&&
                        StringUtils.equals("soporte", rawUserJson.get("role").toString())){
                    userdata = rawUserJson;
                    break;
                }
            }
            if(userdata==null){
                throw new SkipException("No active users");
            }

        } catch (NullPointerException e) {
            throw new SkipException("Issue retrieving user " + e.getMessage());
        }
        return userdata;

    }




}
