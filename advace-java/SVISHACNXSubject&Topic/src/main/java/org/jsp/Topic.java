package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Topic {
	private int id;
	private int lesson;
	public int getId() {
		return id;
	}
	@Value("1")
	public void setId(int id) {
		this.id = id;
	}
	public int getLesson() {
		return lesson;
	}
	@Value("5")
	public void setLesson(int lesson) {
		this.lesson = lesson;
	}
	@Override
	public String toString() {
		return "Topic [id=" + id + ", lesson=" + lesson + "]";
	}
	
}
