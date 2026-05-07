package com.vincent.notes.entity;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Data;

@Entity
@Table(name="tbl_notes")
@Data
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@JsonAutoDetect(
		fieldVisibility = JsonAutoDetect.Visibility.ANY,
		getterVisibility = JsonAutoDetect.Visibility.ANY)
public class Note {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public Long id;
	
	public String title;
	
	public String body;
	
	public String category;
	
	@Override
	public String toString() {
	    return "Note{" +
	            "id=" + id +
	            ", title='" + title + '\'' +
	            ", body='" + body + '\'' +
	            ", category='" + category + '\'' +
	            '}';
	}
}
