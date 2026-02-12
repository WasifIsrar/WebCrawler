package pages;


public class LinkStatus {
	public String uri;
	public int status;
	public String connect_time;
	public LinkStatus(String uri,int status,String connect_time) {
		this.uri=uri;
		this.status=status;
		this.connect_time=connect_time;
	}
	}
	
/*public WebDriver driver;
public List<WebElement> list_Webelements;
public static String base_Url;
public static String title;
public static LinkedList<String> not_Visited=new LinkedList<String>();
public static LinkedList<String> visited=new LinkedList<String>();
public void Get(WebDriver driver,List<String> url) throws Exception{
	this.driver=driver;
	Iterator<String> iterate_urls=url.iterator();
	while(iterate_urls.hasNext()) {
		base_Url=iterate_urls.next();
		driver.navigate().to(base_Url);
		title=driver.getTitle();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		List<WebElement> allURLs = driver.findElements(By.tagName("a"));
		verifyLinks(allURLs);
	
	/*foreach uri in url){
	 * https://xpal.com
	 * https://semdlove.pk
	 * }	 * 
	 
	
	
	
	//System.out.println("Total Links on the Web page:"+allURLs.size());
	//System.out.println();
	/*Iterator<WebElement> iterate=allURLs.iterator();
	while(iterate.hasNext()) {
		url=iterate.next().getText();
		System.out.println (url);
	}
	
	//To fetch all the Links on the web page
		/*for(int i=0;i<allURLs.size();i++)
	    {
	        WebElement E1= allURLs.get(i);
	        String linkUrl= E1.getAttribute("href");
	        //System.out.println(linkUrl.toString());
	        not_Visited.add(linkUrl);
	        verifyLinks(linkUrl);
	    }

		
		
		//Iterate through queue
		Iterator<String> iterate=not_Visited.iterator();
		while(iterate.hasNext()) {
			String urls_notvisited=iterate.next().toString();
			System.out.println("should be empty"+urls_notvisited);
		}
	 Iterator<String> iterate_visited=visited.iterator();
		while(iterate_visited.hasNext()) {
			String urls_visited=iterate_visited.next().toString();
			System.out.println(urls_visited);
		}
		
		}
	
		driver.quit();	
		

}
	//To navigate through all links present on the web page
	public void verifyLinks(List<WebElement> uris) throws Exception{
	//	DateFormat simple = new SimpleDateFormat("dd MMM yyyy HH:mm");
		
        
		
		//System.out.println(allURLs.size());
		for(int i=0;i<uris.size();i++)
	    {
	        WebElement E1= uris.get(i);
	        String linkUrl= E1.getAttribute("href");
			
		        //System.out.println(linkUrl.toString());
			 if(!linkUrl.isBlank()) {
		     not_Visited.add(linkUrl);
			 URL url=new URL(linkUrl);
			 HttpURLConnection httpURLConnect=(HttpURLConnection)url.openConnection();
			 httpURLConnect.setConnectTimeout(5000);
			 httpURLConnect.connect();
			 not_Visited.remove(linkUrl);
			 visited.add(linkUrl);
			 }
			// Date Time=new Date(httpURLConnect.getDate());
			 //int status=httpURLConnect.getResponseCode();
			 //Check if connected url has the host baseUrl
			 //URL base=new URL(base_Url);
			/* if((httpURLConnect.getResponseCode()>=200&&httpURLConnect.getResponseCode()<400)&&(linkUrl.contains(base_Url))) {
				 driver.get(linkUrl);
				 List<WebElement> allUris = driver.findElements(By.tagName("a"));
				 if(allUris.size()>=1)
				 verifyLinks(allUris);*/
		/*	 if(httpURLConnect.getResponseCode()>=400) {
				not_Visited.remove(uri);
				visited.add(uri);
				driver.navigate().to(url);
				
				System.out.println(uri+" - "+httpURLConnect.getResponseMessage()+"is a broken link"+httpURLConnect);
			 }
			 else{
	             System.out.println("("+uri+")"+"Status"+" - "+httpURLConnect.getResponseMessage()+" Time: "+simple.format(Time));
			 }
		}
		
		child_Uri(visited);

}
	public void child_Uri(LinkedList<String> child_list) {
		Iterator<String> iterate_urls=child_list.iterator();
		while(iterate_urls.hasNext()) {
			String uri=iterate_urls.next();
			driver.get(uri);
			if(!driver.getTitle().equals(title)) {
				
			}
		}

	}
	}*/

