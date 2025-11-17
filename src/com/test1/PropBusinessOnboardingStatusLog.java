package com.test1;

public class PropBusinessOnboardingStatusLog {
	private long logId;
	private long onboardingId;
	private String statusStage;
	private String statusDescription;
	private String submittedBy;
	private String submittedString;
	private String approvedBy;
	private String approvedString;
	private String remarks;
	private String status;
	private String logStatus;

	public PropBusinessOnboardingStatusLog() {

	}

	public PropBusinessOnboardingStatusLog(long logId, long onboardingId, String statusStage, String statusDescription,
			String submittedBy, String submittedString, String approvedBy, String approvedString, String remarks,
			String status, String logStatus) {
		super();
		this.logId = logId;
		this.onboardingId = onboardingId;
		this.statusStage = statusStage;
		this.statusDescription = statusDescription;
		this.submittedBy = submittedBy;
		this.submittedString = submittedString;
		this.approvedBy = approvedBy;
		this.approvedString = approvedString;
		this.remarks = remarks;
		this.status = status;
		this.logStatus = logStatus;
	}

	public long getLogId() {
		return logId;
	}

	public void setLogId(long logId) {
		this.logId = logId;
	}

	public long getOnboardingId() {
		return onboardingId;
	}

	public void setOnboardingId(long onboardingId) {
		this.onboardingId = onboardingId;
	}

	public String getStatusStage() {
		return statusStage;
	}

	public void setStatusStage(String statusStage) {
		this.statusStage = statusStage;
	}

	public String getStatusDescription() {
		return statusDescription;
	}

	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public String getSubmittedString() {
		return submittedString;
	}

	public void setSubmittedString(String submittedString) {
		this.submittedString = submittedString;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedString() {
		return approvedString;
	}

	public void setApprovedString(String approvedString) {
		this.approvedString = approvedString;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getLogStatus() {
		return logStatus;
	}

	public void setLogStatus(String logStatus) {
		this.logStatus = logStatus;
	}

}
