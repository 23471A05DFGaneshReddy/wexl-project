class MoveZeros{
public static void main(String args[]){
int arr[]={1,0,2,3,2,0,0,4,5,1};
/*int left=-1;
for(int j=0;j<arr.length;j++){
if(arr[j]==0){
left=j;
break;
}
}
for(int i=left+1;i<arr.length;i++){
if(arr[i]!=0){
int temp=arr[i];
arr[i]=arr[left];
arr[left]=temp;
left++;
}
}
for(int k=0;k<arr.length;k++){
System.out.print(arr[k]+" ");
}*/
int left= 0;
for(int i=0;i<arr.length;i++)
{
if(arr[i]!=0){
arr[left]=arr[i];
left++;
}
}
for(int j=left;j<arr.length;j++){
arr[j]=0;
}
for(int k=0;k<arr.length;k++){
System.out.print(arr[k]+" ");
}
}
}

