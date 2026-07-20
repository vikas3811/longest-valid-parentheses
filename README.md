# longest-valid-parentheses

My Approach to solve this problem: 

1. * First, I used a stack of characters and I pushed every '(' and popped it whenever I found ')' then  I also counted the valid pairs
   * After dryrun with different inputs I thought that counting valid pairs is not enough because the question asks for the longest continuous valid substring
   * I also thought about checking every possible substring (using brute force) but that approach is too slow for the given constraints

2. * Then I thought I should keep track of the positions of the parentheses instead of only the characters So I used a stack of indices
   * I pushed -1 at the beginning as the starting index
   * For every '(', I pushed its index into the stack.
   * For every ')' I popped one index If the stack became empty I pushed the current index as the new starting point else I calculate the current valid substring length using [current index - stack.peek()]        and updated the maximum length

Time Complexity: O(n)
Space Complexity: O(n)
