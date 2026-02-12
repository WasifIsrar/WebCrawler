package pages;

import java.util.ArrayList;
import java.util.List;

public class ResponseResult {
public String domain_Name;
public List<LinkStatus> link_Status=new ArrayList<LinkStatus>();
public ResponseResult(String domain_Name,List<LinkStatus> link_Status) {
	this.domain_Name=domain_Name;
	this.link_Status=link_Status;
}
}
