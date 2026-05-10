package q4;

import java.util.ArrayList;
import java.util.List;

public class ProductMetods 
{
	
	List<ProductVo> list = new ArrayList<ProductVo>();
	
	void listMobiles ()
	{
		for (ProductVo productVo : list) {
			if (productVo.getProductPrice() > 40000 )
			{
				System.out.println(productVo.toString());
			}
		}
	}
	
	void bindingData() 
	{
		ProductVo productVo1 = new ProductVo(101, "iphone 10", "Mobile", 20000.0, 0.2, 2);
		ProductVo productVo2 = new ProductVo(102, "Dell", "Laptop", 20000.0, 0.3 , 4);
		ProductVo productVo3 = new ProductVo(103, "iphone 13", "Mobile", 10000.0, 0.5, 1);
		ProductVo productVo4 = new ProductVo(104, "Lenovo ", "Laptop", 70000.0 , 0.8 , 3);
		ProductVo productVo5 = new ProductVo(105, "iphone 12", "Mobile", 50000.0, 0.5, 6);

		list.add(productVo1);
		list.add(productVo2);
		list.add(productVo3);
		list.add(productVo4);
		list.add(productVo5);

	}
	
	void sortById ()
	{
		list.sort((p1, p2) -> Integer.compare(p1.getProductId(), p2.getProductId()));
		
		for (ProductVo productVo : list) 
		{
			System.out.println(productVo.toString());
		}
	}

}
