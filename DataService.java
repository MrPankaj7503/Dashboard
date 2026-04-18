package com.dashboard.service;

import com.dashboard.model.DataPoint;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;

@Service
public class DataService {

    public List<DataPoint> getData() {
        List<DataPoint> list = new ArrayList<>();

        try {
            // Read file from resources/static folder
            InputStream is = getClass().getClassLoader()
                    .getResourceAsStream("static/sample.csv");

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line;
            boolean header = true;

            while ((line = br.readLine()) != null) {
                if (header) { 
                    header = false; 
                    continue; 
                }

                String[] arr = line.split(",");
                list.add(new DataPoint(arr[0], Integer.parseInt(arr[1])));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}