package java1125;

public class Search {
	// 線性搜尋
    public boolean linear(int num, int[] data) {
		  int i;
		  for (i=0;i<7;i++) {
			    if (num == data[i])
			      {
			       System.out.println("msg from linearSearch : "+num + "位於資料中的第" + (i+1) + "個位置");
			       return true;
			      }			  
		  }
		  return false;
    }
    
    // 二元搜尋
    public boolean binary(int num, int[] data) {
		  //第1個資料的位置,最後1個資料的位置,中間資料的位置
		  int left=0,right=data.length-1,middle=(left+right)/2;		 
		  //左邊資料位置<=右邊資料位置，表示有資料才能搜尋
		  while (left <= right) {		    
		    if (num == data[middle]) //搜尋資料=中間元素
		       break;
		    else if (num > data[middle])
		       left=middle+1; //左邊資料位置=資料中間位置+1
		    else
		       right=middle-1; //右邊資料位置=資料中間位置-1
		   
		    middle=(left+right)/2; //下一次搜尋資料的中間位置
		   }
		  if(left <= right){
			  System.out.println("msg from binarySearch : "+num + "位於資料中的第" + (middle + 1) + "個位置") ; 
			  return true;
		  }
		  else {
			  return false;
		  }
    }
}
