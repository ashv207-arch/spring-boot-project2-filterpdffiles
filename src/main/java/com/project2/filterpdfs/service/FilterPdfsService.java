package com.project2.filterpdfs.service;

import java.io.IOException;
import java.util.List;

public interface FilterPdfsService {

	List<String> getAllPdfFiles() throws IOException;

	List<String> extractAllPdfContents(List<String> pdfPaths);

	
}
