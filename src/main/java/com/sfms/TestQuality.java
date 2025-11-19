package main.java.com.sfms;

import main.java.com.sfms.domain.QualityInspection;
import main.java.com.sfms.service.QualityService;

import java.util.List;

public class TestQuality {

    public static void main(String[] args) {
        QualityService service = new QualityService();

        try {
            List<QualityInspection> inspections = service.getAllInspections();

            System.out.println("Quality inspections in DB:");
            for (QualityInspection qi : inspections) {
                System.out.println(
                        "ID=" + qi.getId() +
                        ", batch=" + qi.getBatchCode() +
                        ", line=" + qi.getLine() +
                        ", inspectedAt=" + qi.getInspectedAt() +
                        ", accepted=" + qi.getAccepted() +
                        ", rejected=" + qi.getRejected() +
                        ", inspector=" + qi.getInspector() +
                        ", remarks=" + qi.getRemarks()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}