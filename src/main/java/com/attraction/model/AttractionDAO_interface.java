package com.attraction.model;

import java.util.*;

public interface AttractionDAO_interface {
          public void insert(AttractionVO attractionVO);
          public void update(AttractionVO attractionVO);
          public void delete(Integer attrId);
          public AttractionVO findByPrimaryKey(Integer attrId );
          public List<AttractionVO> getAll();
         

}
