#set text(size: 16pt)
= Phase 2
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian \
Chris Gutwin, Sam Nygard
#set text(size: 14pt,fill: luma(2))


#set text(size: 12pt)
= Approach
#line(length: 40%,stroke: luma(122))
The way the game works \
-1. 

= Adjustments
#line(length: 40%,stroke: luma(122))
The core idea of the game hasn't changed but the vast majority of UML had to scrapped as it was too complicated
and somewhat incompatible with our current grid class. The only remaining classes are the ones without the $"P_"$ appended to their name.

= Management
#line(length: 40%,stroke: luma(122))
We used a discord group chat to communicate
- merge conflicts
- refactoring/planning
- pushes



= Libraries
#line(length: 40%,stroke: luma(122))
We use the Processing library for rendering 
- Game objects (currently colored rectangles, will switch to textured assets)
- Implicit game loop managed through draw(){}
- Key presses
- Backgrounds
- Text


= Code Quality
#line(length: 40%,stroke: luma(122))
In its current state the code is a bit messy as it has gone through several overlapping refactors. However these refactorings have increased the modularity of code which is of higher priority in this stage of process.

= Challenges
#line(length: 40%,stroke: luma(122))
The biggest challenge was choosing a rendering library as that also affected our thought process for the construction of our classes. First we chose Libgdx because it seemed well suited for making games but it was a bit complicated and could've be a major source of friction. Next we considered Jframe as that a had a lot of tutorials for it and wouldn't have required Maven resulting in less build issues. However we ended up switching to Processing due to its simplicity and having prior experience with it. Getting Processing to work with Maven without crashing proved difficult until we found a fix in this repository \
#set text(luma(140))
#link("https://github.com/micycle1/processing-core-4")
#set text(luma(0))
.