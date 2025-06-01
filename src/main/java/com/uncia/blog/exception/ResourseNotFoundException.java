package com.uncia.blog.exception;

public class ResourseNotFoundException extends RuntimeException   {
	
	Long fieldValue;
	String fieldName;
	String ResourceName;
	
	public ResourseNotFoundException(Long fieldValue, String fieldName, String resourceName) {
		super(String.format("%s Resource not found with %s : %s", resourceName ,fieldName,fieldValue ));
		this.fieldValue = fieldValue;
		this.fieldName = fieldName;
		ResourceName = resourceName;
	}

	public Long getFieldValue() {
		return fieldValue;
	}

	public void setFieldValue(Long fieldValue) {
		this.fieldValue = fieldValue;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getResourceName() {
		return ResourceName;
	}

	public void setResourceName(String resourceName) {
		ResourceName = resourceName;
	}
	
	
}
