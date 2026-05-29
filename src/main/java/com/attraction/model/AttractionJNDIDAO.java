package com.attraction.model;

import java.util.*;
import java.sql.*;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class AttractionJNDIDAO implements AttractionDAO_interface {

    // 透過 JNDI 跟 Tomcat 拿連線池 (Tomcat 設定的名稱叫 jdbc/test1)
    private static DataSource ds = null;
    static {
        try {
            Context ctx = new InitialContext();
            ds = (DataSource) ctx.lookup("java:comp/env/jdbc/test1");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

    private static final String INSERT_STMT = 
        "INSERT INTO ATTRACTION (ATTR_NAME, REGION_ID, CATEGORY_ID, ATTR_ADDRESS, LAT, LNG, ATTR_TEL, OPEN_TIME, ATTR_IMG, IS_OPEN, ATTR_VOTES, ATTR_STARS, AVG_STARS) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String GET_ALL_STMT = 
        "SELECT ATTR_ID, ATTR_NAME, REGION_ID, CATEGORY_ID, ATTR_ADDRESS, LAT, LNG, ATTR_TEL, OPEN_TIME, ATTR_IMG, IS_OPEN, ATTR_VOTES, ATTR_STARS, AVG_STARS FROM ATTRACTION ORDER BY ATTR_ID";
    private static final String GET_ONE_STMT = 
        "SELECT ATTR_ID, ATTR_NAME, REGION_ID, CATEGORY_ID, ATTR_ADDRESS, LAT, LNG, ATTR_TEL, OPEN_TIME, ATTR_IMG, IS_OPEN, ATTR_VOTES, ATTR_STARS, AVG_STARS FROM ATTRACTION WHERE ATTR_ID = ?";
    private static final String DELETE = 
        "DELETE FROM ATTRACTION WHERE ATTR_ID = ?";
    private static final String UPDATE = 
        "UPDATE ATTRACTION SET ATTR_NAME=?, REGION_ID=?, CATEGORY_ID=?, ATTR_ADDRESS=?, LAT=?, LNG=?, ATTR_TEL=?, OPEN_TIME=?, ATTR_IMG=?, IS_OPEN=?, ATTR_VOTES=?, ATTR_STARS=?, AVG_STARS=? WHERE ATTR_ID=?";

    @Override
    public void insert(AttractionVO attractionVO) {
        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = ds.getConnection();
            pstmt = con.prepareStatement(INSERT_STMT);

            pstmt.setString(1, attractionVO.getAttrName());
            pstmt.setInt(2, attractionVO.getRegionId());
            pstmt.setInt(3, attractionVO.getCategoryId());
            pstmt.setString(4, attractionVO.getAttrAddress());
            pstmt.setDouble(5, attractionVO.getLat());
            pstmt.setDouble(6, attractionVO.getLng());
            pstmt.setString(7, attractionVO.getAttrTel());
            pstmt.setString(8, attractionVO.getOpenTime());
            pstmt.setString(9, attractionVO.getAttrImg());
            pstmt.setString(10, attractionVO.getIsOpen());
            
            if (attractionVO.getAttrVotes() != null) pstmt.setInt(11, attractionVO.getAttrVotes());
            else pstmt.setNull(11, java.sql.Types.INTEGER);
            
            if (attractionVO.getAttrStars() != null) pstmt.setInt(12, attractionVO.getAttrStars());
            else pstmt.setNull(12, java.sql.Types.INTEGER);
            
            if (attractionVO.getAvgStars() != null) pstmt.setDouble(13, attractionVO.getAvgStars());
            else pstmt.setNull(13, java.sql.Types.DOUBLE);

            pstmt.executeUpdate();
        } catch (SQLException se) {
            throw new RuntimeException("資料庫錯誤: " + se.getMessage());
        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException se) {}
            if (con != null) try { con.close(); } catch (Exception e) {}
        }
    }

    @Override
    public void update(AttractionVO attractionVO) {
        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = ds.getConnection();
            pstmt = con.prepareStatement(UPDATE);

            pstmt.setString(1, attractionVO.getAttrName());
            pstmt.setInt(2, attractionVO.getRegionId());
            pstmt.setInt(3, attractionVO.getCategoryId());
            pstmt.setString(4, attractionVO.getAttrAddress());
            pstmt.setDouble(5, attractionVO.getLat());
            pstmt.setDouble(6, attractionVO.getLng());
            pstmt.setString(7, attractionVO.getAttrTel());
            pstmt.setString(8, attractionVO.getOpenTime());
            pstmt.setString(9, attractionVO.getAttrImg());
            pstmt.setString(10, attractionVO.getIsOpen());
            
            if (attractionVO.getAttrVotes() != null) pstmt.setInt(11, attractionVO.getAttrVotes());
            else pstmt.setNull(11, java.sql.Types.INTEGER);
            
            if (attractionVO.getAttrStars() != null) pstmt.setInt(12, attractionVO.getAttrStars());
            else pstmt.setNull(12, java.sql.Types.INTEGER);
            
            if (attractionVO.getAvgStars() != null) pstmt.setDouble(13, attractionVO.getAvgStars());
            else pstmt.setNull(13, java.sql.Types.DOUBLE);

            pstmt.setInt(14, attractionVO.getAttrId());

            pstmt.executeUpdate();
        } catch (SQLException se) {
            throw new RuntimeException("資料庫錯誤: " + se.getMessage());
        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException se) {}
            if (con != null) try { con.close(); } catch (Exception e) {}
        }
    }

    @Override
    public void delete(Integer attrNo) {
        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = ds.getConnection();
            pstmt = con.prepareStatement(DELETE);
            pstmt.setInt(1, attrNo);
            pstmt.executeUpdate();
        } catch (SQLException se) {
            throw new RuntimeException("資料庫錯誤: " + se.getMessage());
        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException se) {}
            if (con != null) try { con.close(); } catch (Exception e) {}
        }
    }

    @Override
    public AttractionVO findByPrimaryKey(Integer attrNo) {
        AttractionVO attractionVO = null;
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = ds.getConnection();
            pstmt = con.prepareStatement(GET_ONE_STMT);
            pstmt.setInt(1, attrNo);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                attractionVO = new AttractionVO();
                attractionVO.setAttrId(rs.getInt("ATTR_ID"));
                attractionVO.setAttrName(rs.getString("ATTR_NAME"));
                attractionVO.setRegionId(rs.getInt("REGION_ID"));
                attractionVO.setCategoryId(rs.getInt("CATEGORY_ID"));
                attractionVO.setAttrAddress(rs.getString("ATTR_ADDRESS"));
                attractionVO.setLat(rs.getDouble("LAT"));
                attractionVO.setLng(rs.getDouble("LNG"));
                attractionVO.setAttrTel(rs.getString("ATTR_TEL"));
                attractionVO.setOpenTime(rs.getString("OPEN_TIME"));
                attractionVO.setAttrImg(rs.getString("ATTR_IMG"));
                attractionVO.setIsOpen(rs.getString("IS_OPEN"));
                attractionVO.setAttrVotes(rs.getInt("ATTR_VOTES"));
                attractionVO.setAttrStars(rs.getInt("ATTR_STARS"));
                attractionVO.setAvgStars(rs.getDouble("AVG_STARS"));
            }
        } catch (SQLException se) {
            throw new RuntimeException("資料庫錯誤: " + se.getMessage());
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException se) {}
            if (pstmt != null) try { pstmt.close(); } catch (SQLException se) {}
            if (con != null) try { con.close(); } catch (Exception e) {}
        }
        return attractionVO;
    }

    @Override
    public List<AttractionVO> getAll() {
        List<AttractionVO> list = new ArrayList<>();
        AttractionVO attractionVO = null;
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = ds.getConnection();
            pstmt = con.prepareStatement(GET_ALL_STMT);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                attractionVO = new AttractionVO();
                attractionVO.setAttrId(rs.getInt("ATTR_ID"));
                attractionVO.setAttrName(rs.getString("ATTR_NAME"));
                attractionVO.setRegionId(rs.getInt("REGION_ID"));
                attractionVO.setCategoryId(rs.getInt("CATEGORY_ID"));
                attractionVO.setAttrAddress(rs.getString("ATTR_ADDRESS"));
                attractionVO.setLat(rs.getDouble("LAT"));
                attractionVO.setLng(rs.getDouble("LNG"));
                attractionVO.setAttrTel(rs.getString("ATTR_TEL"));
                attractionVO.setOpenTime(rs.getString("OPEN_TIME"));
                attractionVO.setAttrImg(rs.getString("ATTR_IMG"));
                attractionVO.setIsOpen(rs.getString("IS_OPEN"));
                attractionVO.setAttrVotes(rs.getInt("ATTR_VOTES"));
                attractionVO.setAttrStars(rs.getInt("ATTR_STARS"));
                attractionVO.setAvgStars(rs.getDouble("AVG_STARS"));
                list.add(attractionVO);
            }
        } catch (SQLException se) {
            throw new RuntimeException("資料庫錯誤: " + se.getMessage());
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException se) {}
            if (pstmt != null) try { pstmt.close(); } catch (SQLException se) {}
            if (con != null) try { con.close(); } catch (Exception e) {}
        }
        return list;
    }
}