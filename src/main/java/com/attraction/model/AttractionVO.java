package com.attraction.model;
import java.sql.Date;

public class AttractionVO implements java.io.Serializable{
	private Integer attrId;
    private String attrName;
    private Integer regionId;
    private Integer categoryId;
    private String attrAddress;
    private Double lat;
    private Double lng;
    private String attrTel;
    private String openTime;
    private String attrImg;
    private String isOpen;
    private Integer attrVotes;
    private Integer attrStars;
    private Double avgStars;
    
	public Integer getAttrId() {
		return attrId;
	}
	public void setAttrId(Integer attrId) {
		this.attrId = attrId;
	}
	public String getAttrName() {
		return attrName;
	}
	public void setAttrName(String attrName) {
		this.attrName = attrName;
	}
	public Integer getRegionId() {
		return regionId;
	}
	public void setRegionId(Integer regionId) {
		this.regionId = regionId;
	}
	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	public String getAttrAddress() {
		return attrAddress;
	}
	public void setAttrAddress(String attrAddress) {
		this.attrAddress = attrAddress;
	}
	public Double getLat() {
		return lat;
	}
	public void setLat(Double lat) {
		this.lat = lat;
	}
	public Double getLng() {
		return lng;
	}
	public void setLng(Double lng) {
		this.lng = lng;
	}
	public String getAttrTel() {
		return attrTel;
	}
	public void setAttrTel(String attrTel) {
		this.attrTel = attrTel;
	}
	public String getOpenTime() {
		return openTime;
	}
	public void setOpenTime(String openTime) {
		this.openTime = openTime;
	}
	public String getAttrImg() {
		return attrImg;
	}
	public void setAttrImg(String attrImg) {
		this.attrImg = attrImg;
	}
	public String getIsOpen() {
		return isOpen;
	}
	public void setIsOpen(String isOpen) {
		this.isOpen = isOpen;
	}
	public Integer getAttrVotes() {
		return attrVotes;
	}
	public void setAttrVotes(Integer attrVotes) {
		this.attrVotes = attrVotes;
	}
	public Integer getAttrStars() {
		return attrStars;
	}
	public void setAttrStars(Integer attrStars) {
		this.attrStars = attrStars;
	}
	public Double getAvgStars() {
		return avgStars;
	}
	public void setAvgStars(Double avgStars) {
		this.avgStars = avgStars;
	}
	
}	