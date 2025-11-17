package com.test1;

public class PropBusinessOnboarding {
	private long onboardingId;
	private String businessName;
	private String businessPhone;
	private String businessEmail;
	private String industryType;
	private String country;
	private String whatsappAccountStatus;
	private String createdBy;
	private String createdString;
	private String lastModifiedBy;
	private String lastModifiedString;
	private String approvedString;
	private String approvalRemarks;

	public PropBusinessOnboarding() {

	}

	public PropBusinessOnboarding(long onboardingId, String businessName, String businessPhone, String businessEmail,
			String industryType, String country, String whatsappAccountStatus, String createdBy, String createdString,
			String lastModifiedBy, String lastModifiedString, String approvedString, String approvalRemarks) {
		super();
		this.onboardingId = onboardingId;
		this.businessName = businessName;
		this.businessPhone = businessPhone;
		this.businessEmail = businessEmail;
		this.industryType = industryType;
		this.country = country;
		this.whatsappAccountStatus = whatsappAccountStatus;
		this.createdBy = createdBy;
		this.createdString = createdString;
		this.lastModifiedBy = lastModifiedBy;
		this.lastModifiedString = lastModifiedString;
		this.approvedString = approvedString;
		this.approvalRemarks = approvalRemarks;
	}

	public long getOnboardingId() {
		return onboardingId;
	}

	public void setOnboardingId(long onboardingId) {
		this.onboardingId = onboardingId;
	}

	public String getBusinessName() {
		return businessName;
	}

	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}

	public String getBusinessPhone() {
		return businessPhone;
	}

	public void setBusinessPhone(String businessPhone) {
		this.businessPhone = businessPhone;
	}

	public String getBusinessEmail() {
		return businessEmail;
	}

	public void setBusinessEmail(String businessEmail) {
		this.businessEmail = businessEmail;
	}

	public String getIndustryType() {
		return industryType;
	}

	public void setIndustryType(String industryType) {
		this.industryType = industryType;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getWhatsappAccountStatus() {
		return whatsappAccountStatus;
	}

	public void setWhatsappAccountStatus(String whatsappAccountStatus) {
		this.whatsappAccountStatus = whatsappAccountStatus;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedString() {
		return createdString;
	}

	public void setCreatedString(String createdString) {
		this.createdString = createdString;
	}

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public String getLastModifiedString() {
		return lastModifiedString;
	}

	public void setLastModifiedString(String lastModifiedString) {
		this.lastModifiedString = lastModifiedString;
	}

	public String getApprovedString() {
		return approvedString;
	}

	public void setApprovedString(String approvedString) {
		this.approvedString = approvedString;
	}

	public String getApprovalRemarks() {
		return approvalRemarks;
	}

	public void setApprovalRemarks(String approvalRemarks) {
		this.approvalRemarks = approvalRemarks;
	}

}
