package model;

public class AnalyticsReport {

    private final int reportId;
    private final double watchTime;
    private final double completionRate;

    public AnalyticsReport(int reportId, double watchTime, double completionRate) {
        this.reportId = reportId;
        this.watchTime = watchTime;
        this.completionRate = completionRate;
    }

    public int getReportId() {
        return reportId;
    }

    public double getWatchTime() {
        return watchTime;
    }

    public double getCompletionRate() {
        return completionRate;
    }
}