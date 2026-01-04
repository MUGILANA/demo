package aadharcard;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class persondetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String gender;
	private long phone;
	private int age;
	
	@OneToOne
	
	@JoinColumn
	private aadharno  adharCard;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public aadharno getAdharCard() {
		return adharCard;
	}

	public void setAdharCard(aadharno adharCard) {
		this.adharCard = adharCard;
	}

	@Override
	public String toString() {
		return "persondetail [id=" + id + ", name=" + name + ", gender=" + gender + ", phone=" + phone + ", age=" + age
				+ ", adharCard=" + adharCard + "]";
	}
	
	

	

	

}



