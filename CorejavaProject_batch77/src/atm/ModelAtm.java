package atm;

public class ModelAtm {
	int cid;
	String cname;
	double amount;
	long accountum;
	String pin;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public long getAccountum() {
		return accountum;
	}
	public void setAccountum(long accountum) {
		this.accountum = accountum;
	}
	public String getPin() {
		return pin;
	}
	public void setPin(String pin) {
		this.pin = pin;
	}
	@Override
	public String toString() {
		return "ModelAtm [cid=" + cid + ", cname=" + cname + ", amount=" + amount + ", accountum=" + accountum
				+ ", pin=" + pin + "]";
	}
	
	
}
