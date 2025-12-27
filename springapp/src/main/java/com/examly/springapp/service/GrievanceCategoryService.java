package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.GrievanceCategory;

public interface GrievanceCategoryService {

    List<GrievanceCategory> search(String query);
}

