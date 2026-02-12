
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;
import pages.MainPage;
import pages.ResponseResult;
import pages.LinkStatus;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.fasterxml.jackson.databind.ObjectMapper;




public class Execution {
private static WebDriver driver;
private static MainPage page;
private static String base_URL;
private static List<String> not_Visited=new ArrayList<String>();
private static List<String> hrefs=new ArrayList<String>();
private static List<String> outer=new ArrayList<String>();
private static List<String> inner=new ArrayList<String>();
private static List<String> domains=new ArrayList<String>();
private static ResponseResult obj_response;
//private static List<ResponseResult> response_result=new ArrayList<ResponseResult>();
public static LinkStatus link_Status;
public static List<LinkStatus> list_linkstatus=new ArrayList<LinkStatus>();
static Instant start;
static Instant end;
private static List <String> titles=new ArrayList<String>();
private static File file=new File("ResponseCode.json");



public static void main(String[] args){
	
	page=new MainPage();
	domains.add("https://app-bnzdemo-dev.azurewebsites.net/");
	Iterator<String> iterate_domains=domains.iterator();
	while(iterate_domains.hasNext()) {
	String domain=iterate_domains.next();
	setup(domain);
	start=Instant.now();
	base_URL=domain;
	String title=driver.getTitle();
	titles.add(title);
	enqueue(domain);
	List<String> list_uris=page.gethrefs(driver);
	List<String> final_listuris = list_uris.stream().distinct().collect(Collectors.toList());
	hrefs.addAll(final_listuris);
	if(final_listuris.isEmpty()) 
	continue;
	test(final_listuris);
	driver.quit();
	not_Visited.addAll(outer); 
	for(String nv:not_Visited) {
	if(!nv.contains("mailto")) {
	try {
	    getCode(nv);
	    }
	catch(Exception e){
		e.printStackTrace();
	    }}}
	inner.clear();
    outer.clear();
	not_Visited.clear();
	titles.clear();
	obj_response=new ResponseResult(base_URL,list_linkstatus);
	//response_result.add(obj_response);
	//list_linkstatus.clear();
	}	
	ObjectMapper mapper = new ObjectMapper();
    try {  
        mapper.writeValue(file, obj_response);
    } catch (IOException e) {  
        e.printStackTrace();  
    }  
}

public static void setup(String url) {
	// Selenium 4.6+ uses Selenium Manager to auto-download matching ChromeDriver
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	try {
	driver.navigate().to(url);
	}
	catch(Exception e) {
		System.out.println(e);
	}
}

public static void enqueue(String uri) {
	not_Visited.add(uri);
}
public static void test(List <String> uris) {

	Iterator<String> iterate_uris=uris.iterator();
	while(iterate_uris.hasNext()){
		String uri=iterate_uris.next();
		
		if(!uri.startsWith(base_URL)) {
			outer.add(uri);
		}
		else {
			inner.add(uri);
		}
	}
	List<String> inn=new ArrayList<String>(inner);
	for(String c_uri:inn) {
		inner.remove(c_uri);
		if(!not_Visited.contains(c_uri)) {
		driver.navigate().to(c_uri);
		enqueue(c_uri);
		String title=driver.getTitle();
		if(titles.contains(title))
			continue;
		titles.add(title);
		List<String> list_uris=page.gethrefs(driver);
		list_uris.removeAll(hrefs);
		List<String> final_listuris = list_uris.stream().distinct().collect(Collectors.toList());
		hrefs.addAll(final_listuris);
		if(final_listuris.isEmpty())
			continue;
		test(final_listuris);
		}
	}
}
public static void getCode(String link) throws Exception{
 	URL url=new URL(link);
 	HttpURLConnection httpURLConnect=(HttpURLConnection)url.openConnection();
 	httpURLConnect.setConnectTimeout(10000);
    httpURLConnect.connect();
    int code=httpURLConnect.getResponseCode();
    long date=httpURLConnect.getDate();
    SimpleDateFormat formatter=new SimpleDateFormat("dd MMMM yyyy HH:mm");
    String time=date!=0 ? formatter.format(new java.util.Date(date)) : "N/A";
    toJSON(link,code,time);
}
public static void toJSON(String uri,int status, String time) {
		link_Status=new LinkStatus(uri,status,time);
		list_linkstatus.add(link_Status);
}}