import java.util.Stack;
class stkrevarr{
public static void main(String[] args){
int[] arr = {10,20,30,40};
Stack<Integer> stack = new Stack<>();
for(int num:arr){
stack.push(num);
}
while(!stack.isEmpty()){
System.out.print(stack.pop()+" ");
}
}
}