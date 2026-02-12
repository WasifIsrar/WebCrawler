package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.*;

public class MainPage {
private WebDriver driver;
private By url=By.tagName("a");
private By img=By.tagName("img");


public List<String> gethrefs(WebDriver driver){
	List<String> hrefs=new ArrayList<String>();
	this.driver=driver;
	List <WebElement> list_allURLs=driver.findElements(url);
	if(list_allURLs.size()>=1) {
	for(WebElement link:list_allURLs) {
		WebElement uri=link;
		String href=uri.getAttribute("href");
		if(href!=null) {
		if(href.isEmpty()) 
			continue;
		hrefs.add(href);
	}
		}}
	return hrefs;
}
public List<String> getsrc(WebDriver driver){
	List<String> list_src=new ArrayList<String>();
	this.driver=driver;
	List <WebElement> list_allsrcs=driver.findElements(img);
	if(list_allsrcs.size()>=1) {
		for(WebElement link:list_allsrcs) {
			WebElement img=link;
			String src=img.getAttribute("src");
			if(src!=null) {
			if(src.isEmpty()) 
				continue;
			list_src.add(src);
			}}}
		return list_src;	
}

public String getTitle() {
	return(driver.getTitle());
}
}
