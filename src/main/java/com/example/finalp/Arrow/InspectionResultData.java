package com.example.finalp.Arrow;

import com.example.finalp.Arrow.QCStaffModel.ViewPervInspectionReport;
import java.util.ArrayList;

public class InspectionResultData {
    private static final ArrayList<ViewPervInspectionReport> inspectionResults = new ArrayList<>();

    public static ArrayList<ViewPervInspectionReport> getInspectionResults() {
        return inspectionResults;
    }
}

