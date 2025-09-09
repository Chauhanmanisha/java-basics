public class queueArray1 {
    static class queue{
         int arr[];
         int rear;
         int front;
         int size;

        queue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        public  boolean isEmpty(){
            return rear == -1 && front == -1;
        }

        public  boolean isfull(){
            return (rear + 1) % size == front;
        }

        // Add
        public  void add(int data){
            if(isfull()){
                System.out.println("queue is full");
                return ;
            }
            // Add 1st element
            if(front == -1){
                 front = 0;
            }

            rear = (rear + 1) % size;
            arr[rear] = data;

        }

        // Remove
        public  int remove(){
            if(isEmpty()){
               System.out.println("queue is Empty");
               return -1;
            }
            
            int result = arr[front];
            // last element delete
            if(rear == front){
                return rear = front = -1;
            }else{
                front = (front+1) % size;
            }

            return result;
        }

        // peek
         public int peek(){
            if(isEmpty()){
                System.out.println("queue is empty");
                return -1; 
            }
            
            return arr[front];
        }

    }

    public static void main(String args[]){
        queue q = new queue(5);

        q.add(1);
        q.add(2);
        q.add(3);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
