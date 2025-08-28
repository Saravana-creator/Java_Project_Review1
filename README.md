Project Explanation :
     -> This is a java-based console program which analyze the code snippets and generate like:
     1. Line by line explanation based on the program.
     2. Execution flow of the program.
     3. Variables used in the program.
__________________________________________________________________________________________________

Problem Statement :
     -> Students when they write the code it is difficult to explain the complex code and loops 
        inside the code.
     -> CodeMap is the solution which will explain about :
        1. Line by line execution.
        2. Code explanation.
        3. Control flow/ flow chart.
        4. Methods,variables used in the program.
___________________________________________________________________________________________________

Target users :
     1. Students pursuing degree.
     2. Graduates who finished the degree.
     3. Employees who are currently working in the company.
___________________________________________________________________________________________________

Features used :
     1. Parse looping statements like (for,while,do while) and the conditional statements like if,
     if-else,if else if...
     2. Generate textual explanation of the code in a brief and also in a summary.
     3.Display the flow chart dynamically for better understanding.
___________________________________________________________________________________________________
Technologies :
     1. Java.
     2. OOP concepts like abstraction,encapsulation,inheritance.
     3. Threads concept.
     4. Exception handling for custom exceptions for invalid code.
___________________________________________________________________________________________________ 

code structure :

REVIEW-1_JAVA_PROJECT/
 ├── src/
 │    ├── DynamicCodeExplainer.java
 │    ├── service/
 │    │     ├── CodeAnalyzer.java
 │    │     ├── ExplanationGenerator.java
 │    │     └── FlowChartGenerator.java
 │    └── model/
 │          └── AnalysisResult.java   
 └── README.md
____________________________________________________________________________________________________

Sample output :

? Dynamic Code Explainer
Enter Java code (type 'END' to finish, 'HELP' for examples):
class Solution {
public:
    vector<int> sortArray(vector<int>& nums) {
        heapSort(nums);       
        return nums;
    }

private:
    void heapSort(vector<int>& nums) {
        int n = nums.size();  
        // Build max-heap     
        for (int i = n / 2 - 1; i >= 0; --i)
            maxHeapify(nums, n, i);

        // Extract one by one 
        for (int i = n - 1; i > 0; --i) {
            swap(nums[0], nums[i]);
            maxHeapify(nums, i, 0);
        }
    }

    void maxHeapify(vector<int
>& nums, int heapSize, int i) {
        int largest = i;
        int left = 2 * i + 1; 
        int right = 2 * i + 2;


        if (left < heapSize &&
 nums[left] > nums[largest])
            largest = left;
        if (right < heapSize && nums[right] > nums[largest])

            largest = right;  
        if (largest != i) {
            swap(nums[i], nums[largest]);
            maxHeapify(nums, heapSize, largest);
        }
    }
};
END

? Real-time Execution:        
?? Executing Line 1: class Solution { ?
?? Executing Line 2: public: ?
?? Executing Line 3: Call: sortArray() ?
?? Executing Line 4: Call: heapSort() ?
?? Executing Line 5: return nums; ?
?? Executing Line 6: } ?
?? Executing Line 8: private: ?
?? Executing Line 9: Call: heapSort() ?
? Executing Line 10: n (int) = nums.size() ?
? Executing Line 12: i (int) = [calculated: n / 2 - 1 i >] ?
?? Executing Line 13: Call: maxHeapify() ?
? Executing Line 16: i (int) = [calculated: n - 1 i > 0 --i) {] ?
?? Executing Line 17: Call: swap() ?
?? Executing Line 18: Call: maxHeapify() ?
?? Executing Line 19: } ?
?? Executing Line 20: } ?
? Executing Line 22: heapSize (int) = 0 ?
? Executing Line 23: largest (int) = [calculated: n - 1 i > 0 --i) {] ?
? Executing Line 24: left (int) = [calculated: 2 * i + 1] ? 
? Executing Line 25: right (int) = [calculated: 2 * i + 2] ?
? Executing Line 27: Conditional branch ?
?? Executing Line 28: largest = [calculated: 2 * i + 1] ?   
? Executing Line 29: Conditional branch ?
?? Executing Line 30: largest = [calculated: 2 * i + 2] ?   
? Executing Line 31: Conditional branch ?
?? Executing Line 32: Call: swap() ?
?? Executing Line 33: Call: maxHeapify() ?
?? Executing Line 34: } ?
?? Executing Line 35: } ?
?? Executing Line 36: }; ?

? Analysis Summary:
Lines: 30, Complexity: 40     
? statement: 10
? declaration: 7
? assignment: 2
? method: 8
? condition: 3

? Variables:
  largest = [calculated: 2 * i + 2]
  i = [calculated: n - 1 i > 0 --i) {]
  heapSize = 0
  right = [calculated: 2 * i + 2]
  left = [calculated: 2 * i + 1]
  n = nums.size()


? Execution Flow:
?? Line 1: class Solution {   
?? Line 2: public:
?? Line 3: Call: sortArray()  
?? Line 4: Call: heapSort()   
?? Line 5: return nums;       
?? Line 6: }
?? Line 8: private:
?? Line 9: Call: heapSort()   
? Line 10: n (int) = nums.size()
? Line 12: i (int) = [calculated: n / 2 - 1 i >]
?? Line 13: Call: maxHeapify()
? Line 16: i (int) = [calculated: n - 1 i > 0 --i) {]       
?? Line 17: Call: swap()      
?? Line 18: Call: maxHeapify()
?? Line 19: }
?? Line 20: }
? Line 22: heapSize (int) = 0 
? Line 23: largest (int) = [calculated: n - 1 i > 0 --i) {] 
? Line 24: left (int) = [calculated: 2 * i + 1]
? Line 25: right (int) = [calculated: 2 * i + 2]
? Line 27: Conditional branch 
?? Line 28: largest = [calculated: 2 * i + 1]
? Line 29: Conditional branch 
?? Line 30: largest = [calculated: 2 * i + 2]
? Line 31: Conditional branch 
?? Line 32: Call: swap()
?? Line 33: Call: maxHeapify()
?? Line 34: }
?? Line 35: }
?? Line 36: };
__________________________________________________________________________________________________
