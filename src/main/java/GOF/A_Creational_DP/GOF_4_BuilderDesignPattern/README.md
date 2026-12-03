Anemic model and builder antipattern
- Data Field
- Rich Data Model
- Builder DP is useful when we have complext Object 
- For 2 Parameter : Builder DP is not correct
Too Many Field -> TeleScoping Constructor Problem will came into the picture..
---
Builder DP Can be Implemented by 
1. By HashMap Approach
2. By Using Class
---
If we return void, then we cannot use Method chaining on top of this.
---
We can Solve Builder DP With record Class as well
https://www.javaguides.net/2023/12/builder-pattern-with-java-records.html
-------------------------

Outer Class
Field : private final 
Constructor : AllArgsConstructor (Argument type BuilderObject)
Getter : Yes
Setter : No 
Additional Method : getMethod to Get Builder 

Inner Class : static Nested Class
Field  : private 
Constructor : NO
Getter : NO
Setter : Of BuilderType 
Additional Method : build Method 


