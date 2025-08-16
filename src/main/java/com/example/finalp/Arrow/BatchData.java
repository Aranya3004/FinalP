package com.example.finalp.Arrow;

import com.example.finalp.Arrow.QCStaffModel.ViewListBatchesInspection;
import java.util.ArrayList;

public class BatchData {
    private static final ArrayList<ViewListBatchesInspection> batches = new ArrayList<>();

    public static ArrayList<ViewListBatchesInspection> getBatches() {
        return batches;
    }
}
