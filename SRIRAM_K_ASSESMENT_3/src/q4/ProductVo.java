package q4;

public class ProductVo
{
	
	private int productId;
	
	private String productName;
	
	private String productCategory;
	
	private double productPrice;
	
	private double productDiscount;
	
	private int productQuantity;
	
	ProductVo(int productId, String productName, String productCategory, double productPrice,
			double productDiscount, int productQuantity)
	{
		this.productId = productId;
		this.productName = productName;
		this.productCategory = productCategory;
		this.productPrice = productPrice;
		this.productDiscount = productDiscount;
		this.productQuantity = productQuantity;
	}

	public int getProductId() 
	{
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public String getProductCategory()
	{
		return productCategory;
	}

	public double getProductPrice() 
	{
		return productPrice;
	}

	public double getProductDiscount() 
	{
		return productDiscount;
	}

	public int getProductQuantity() 
	{
		return productQuantity;
	}

	@Override
	public String toString()
	{
		return productId + "|" + productName + "|"
				+ productCategory + "|" + productPrice + "|" + productDiscount
				+ "|" + productQuantity ;
	}

}
