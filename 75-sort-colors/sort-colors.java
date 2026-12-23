class Solution {
    public void sortColors(int[] arr) {
         int n= arr.length;
        //   int noOfRed=0, nomOfWhite=0;
        //   for( int i=0 ; i<n; i++){
        //      if(nums[i]==0) noOfRed++;
        //        if(nums[i]==1)nomOfWhite++;

        //   }
        //    for(int i=0 ; i< n; i++){
        //      if(n<noOfRed) nums[i]=0;
        //       else if(n<noOfRed+nomOfWhite) nums[i]=1;
        //        else {
        //          nums[i]=2;
        //        }
        //    }
         int mid=0, low=0, high= n-1;
          while( mid<=high){
             if(arr[mid]==0){
                 int temp = arr[mid];
                  arr[mid]= arr[low];
                   arr[low]= temp;
                    low++; mid++;
             }
              else if(arr[mid]==1){
                 mid++;
              }
               else{
                 int temp = arr[mid];
                  arr[mid]= arr[high];
                   arr[high]= temp;
                     high--;
               }
          }
        
    }
}