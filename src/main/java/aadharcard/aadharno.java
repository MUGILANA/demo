package aadharcard;

import jakarta.persistence.*;

@Entity

public class aadharno {
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ano;
	private String fathername;
	private String  dob;
	private String address;
	private int pincode;
	
	@OneToOne(mappedBy = "adharCard")
	
	private persondetail Person;

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public String getFathername() {
		return fathername;
	}

	public void setFathername(String fathername) {
		this.fathername = fathername;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public persondetail getPerson() {
		return Person;
	}

	public void setPerson(persondetail person) {
		Person = person;
	}

	@Override
	public String toString() {
		return "aadharno [ano=" + ano + ", fathername=" + fathername + ", dob=" + dob + ", address=" + address
				+ ", pincode=" + pincode + ", Person=" + Person + "]";
	}

	

}


