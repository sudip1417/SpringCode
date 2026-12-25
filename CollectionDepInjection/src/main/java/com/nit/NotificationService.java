package com.nit;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class NotificationService {

	private List<String> notificationTypeService;
	private Set<String> serviceRegions;
	private Map<String, String> notificationProvider;
	private Properties basicConfigProperties;

	public List<String> getNotificationTypesService() {
		return notificationTypeService;
	}

	public void setNotificationTypesService(List<String> notificationTypeService) {
		this.notificationTypeService = notificationTypeService;
	}

	public Set<String> getServiceRegions() {
		return serviceRegions;

	}

	public void setServiceRegions(Set<String> serviceRegions) {
		this.serviceRegions = serviceRegions;
	}

	public Map<String, String> getNotificationProvider() {
		return notificationProvider;
	}

	public void setNotification(Map<String, String> notificationProvider) {
		this.notificationProvider = notificationProvider;
	}

	public Properties getBasicConfProperties() {
		return basicConfigProperties;
	}

	public void setBasicConfProperties() {
		this.basicConfigProperties = basicConfigProperties;
	}

	@Override
	public String toString() {
		return "NotificationService [notificationTypeService=" + notificationTypeService + ", serviceRegions="
				+ serviceRegions + ", notificationProvider=" + notificationProvider + ", basicConfigProperties="
				+ basicConfigProperties + "]";
	}

}
