package com.attraction.controller;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import com.attraction.model.AttractionService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/attraction.do")
@MultipartConfig
public class AttractionServlet extends HttpServlet {

    // 瀏覽器預設的請求方式通常是 Get，我們把它導向 Post 統一處理
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doPost(req, res);
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // 1. 設定編碼，防止網頁傳過來的中文變成亂碼
        req.setCharacterEncoding("UTF-8");
        
        // 抓取網頁傳來的一個隱藏欄位，告訴我們現在要做什麼動作 (例如："insert")
        String action = req.getParameter("action");

        // =======================================================
        // 處理【新增景點】的請求
        // =======================================================
        if ("insert".equals(action)) { 

            // 準備一個 Map 來裝錯誤訊息。如果等一下檢查發現漏填，就把警告字眼塞進去
            Map<String, String> errorMsgs = new LinkedHashMap<String, String>();
            req.setAttribute("errorMsgs", errorMsgs); // 把錯誤清單存進 request，等一下網頁才拿得到

            try {
                // 2. 接收網頁傳來的參數，並執行「錯誤處理」(防呆機制)
                
                // 檢查景點名稱
                String attrName = req.getParameter("attrName");
                if (attrName == null || attrName.trim().length() == 0) {
                    errorMsgs.put("attrName", "景點名稱請勿空白");
                }
                
                // 檢查景點地址
                String attrAddress = req.getParameter("attrAddress");
                if (attrAddress == null || attrAddress.trim().length() == 0) {
                    errorMsgs.put("attrAddress", "景點地址請勿空白");
                }

                // 檢查數字欄位 (如果沒填或是填錯，會發生 Exception，我們把它抓起來)
                Integer regionId = null;
                try {
                    regionId = Integer.valueOf(req.getParameter("regionId").trim());
                } catch (NumberFormatException e) {
                    errorMsgs.put("regionId", "縣市編號請填寫數字");
                }

                // --- 先跑通，先不寫防呆，直接接收 ---
                Integer categoryId = Integer.valueOf(req.getParameter("categoryId").trim());
                Double lat = Double.valueOf(req.getParameter("lat").trim());
                Double lng = Double.valueOf(req.getParameter("lng").trim());
                String attrTel = req.getParameter("attrTel");
                String openTime = req.getParameter("openTime");
                String attrImg = req.getParameter("attrImg"); // 圖片網址
                String isOpen = req.getParameter("isOpen");
                Integer attrVotes = 0; // 預設 0 人評分
                Integer attrStars = 0; // 預設 0 顆星
                Double avgStars = 0.0; // 預設 0.0 顆星

                // 如果 errorMsgs 裡面有東西，代表前面檢查出錯了！
                if (!errorMsgs.isEmpty()) {
                    // 把剛剛填錯的資料保留下來，連同錯誤訊息一起「退回」給新增網頁
                    // 這樣客人就不用全部重填一次
                    RequestDispatcher failureView = req.getRequestDispatcher("/addAttraction.jsp");
                    failureView.forward(req, res);
                    return; // 程式中斷，不要往下執行
                }

                // 3. 資料都沒問題，呼叫 Service (大廚) 來幫忙存進資料庫
                AttractionService attrSvc = new AttractionService();
                attrSvc.addAttraction(attrName, regionId, categoryId, attrAddress, lat, lng, 
                                      attrTel, openTime, attrImg, isOpen, attrVotes, attrStars, avgStars);

                // 4. 新增成功！把網頁導向「查詢全部」的頁面，讓客人看到剛剛新增的心血
                RequestDispatcher successView = req.getRequestDispatcher("/listAllAttractions.jsp");
                successView.forward(req, res);

            } catch (Exception e) {
                // 這是最後的保險，如果發生不可預期的錯誤，至少要把訊息印在網頁上
                errorMsgs.put("Exception", e.getMessage());
                RequestDispatcher failureView = req.getRequestDispatcher("/addAttraction.jsp");
                failureView.forward(req, res);
            }
        }
    }
}
