package com.attraction.model;

import java.util.List;

public class AttractionService {

    private AttractionDAO_interface dao;

    // 建構子：Service 誕生時，自動配發一個 DAO 給它用
    public AttractionService() {
        dao = new AttractionJNDIDAO();
    }

    // 1. 新增景點
    public AttractionVO addAttraction(String attrName, Integer regionId, Integer categoryId, 
            String attrAddress, Double lat, Double lng, String attrTel, String openTime, 
            String attrImg, String isOpen, Integer attrVotes, Integer attrStars, Double avgStars) {

        AttractionVO attractionVO = new AttractionVO();
        
        // 把傳進來的參數，一個一個裝進 VO 裡
        attractionVO.setAttrName(attrName);
        attractionVO.setRegionId(regionId);
        attractionVO.setCategoryId(categoryId);
        attractionVO.setAttrAddress(attrAddress);
        attractionVO.setLat(lat);
        attractionVO.setLng(lng);
        attractionVO.setAttrTel(attrTel);
        attractionVO.setOpenTime(openTime);
        attractionVO.setAttrImg(attrImg);
        attractionVO.setIsOpen(isOpen);
        attractionVO.setAttrVotes(attrVotes);
        attractionVO.setAttrStars(attrStars);
        attractionVO.setAvgStars(avgStars);
        
        // 叫 DAO 把這包 VO 存進資料庫
        dao.insert(attractionVO);
        
        return attractionVO;
    }

    // 2. 修改景點
    public AttractionVO updateAttraction(Integer attrId, String attrName, Integer regionId, Integer categoryId, 
            String attrAddress, Double lat, Double lng, String attrTel, String openTime, 
            String attrImg, String isOpen, Integer attrVotes, Integer attrStars, Double avgStars) {

        AttractionVO attractionVO = new AttractionVO();
        
        attractionVO.setAttrId(attrId); // 修改必須要有編號
        attractionVO.setAttrName(attrName);
        attractionVO.setRegionId(regionId);
        attractionVO.setCategoryId(categoryId);
        attractionVO.setAttrAddress(attrAddress);
        attractionVO.setLat(lat);
        attractionVO.setLng(lng);
        attractionVO.setAttrTel(attrTel);
        attractionVO.setOpenTime(openTime);
        attractionVO.setAttrImg(attrImg);
        attractionVO.setIsOpen(isOpen);
        attractionVO.setAttrVotes(attrVotes);
        attractionVO.setAttrStars(attrStars);
        attractionVO.setAvgStars(avgStars);
        
        dao.update(attractionVO);
        
        return attractionVO;
    }

    // 3. 刪除景點
    public void deleteAttraction(Integer attrId) {
        dao.delete(attrId);
    }

    // 4. 查詢單筆景點
    public AttractionVO getOneAttraction(Integer attrId) {
        return dao.findByPrimaryKey(attrId);
    }

    // 5. 查詢全部景點
    public List<AttractionVO> getAll() {
        return dao.getAll();
    }
}
