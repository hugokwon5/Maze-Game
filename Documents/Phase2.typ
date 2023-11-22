#set text(size: 18pt) 
= Phase 2
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian,
Chris Gutwin, Sam Nygard
#set text(size: 14pt,fill: luma(2))
#line(length: 100%,stroke: luma(22))

#set text(size: 12pt)
= Approach
#line(length: 60%,stroke: luma(22))
Broadly, the way currently game works is:
 - 1 $" "" " $ We make a 2D array of chars for all the static grid elements (wall, path)
 - 2 $" "" " $ On top of it we sprinkle reward objects and punishments wherever there isn't a wall
- 3 $" "" " $ Then we randomly place moving enemies wherever there isn't wall
  - 3.1 $" "" " $  Pathfinding works by checking the enemy's postion from the player's and moving in that direction
  - 3.2 $" "" " $  To avoid the enemies getting stuck, every second they move in a random direction
- 4 $" "" " $ Initialize player
- 5 $" "" " $ Once the player collects all the rewards, the next level tile appears
We have all these objects in a render loop in P_Game which records key presses, manages menus, and changes object's state.

\ 
= Adjustments
#line(length: 60%,stroke: luma(22))
The core idea of the game hasn't changed but the vast majority of UML had to be scrapped as it was too complicated
and somewhat incompatible with our current grid class. The only remaining classes are the ones without the $"P_"$ appended to their name.
\ \ 
= Management
#line(length: 60%,stroke: luma(22))
We used a discord group chat to communicate
- merge conflicts
- refactoring/planning
- pushes
Although we all contributed to different parts of the code, our roles could roughly be divided into: \ \ 
$"Chris" &->"rewards classes" \
"Sam" &->"grid classes" \
"Hugo" &-> "game state" \ 
"Shervin"& -> "rendering" $


#pagebreak()
= Libraries
#line(length: 60%,stroke: luma(22))
We use the Processing library for:
- Rendering game objects (currently colored rectangles, will switch to textured assets)
- Implicit game loop managed through draw(){}
- Key presses
- Backgrounds
- Text

\
= Code Quality
#line(length: 60%,stroke: luma(22))
In its current state the code is a bit messy as it has gone through several overlapping refactors and the rendering is simpler to handle when it is all contained in a single function call [draw()]. However these refactorings have increased the modularity of the code which is of higher priority in this stage of the process. We've also used Javadocs to improve the readability of our code. 

\ 
= Challenges
#line(length: 60%,stroke: luma(22))
The biggest challenge was choosing a rendering library as that also affected our thought process for the construction of our classes. First we chose Libgdx because it seemed well suited for making games but it was a bit complicated and could've been a major source of friction. Next we considered Jframe as that a had a lot of tutorials for it and wouldn't have required Maven resulting in less build issues. However we ended up switching to Processing due to its simplicity and having prior experience with it. Getting Processing to work with Maven without crashing proved difficult until we found a fix in this repository \
#set text(luma(140))
#link("https://github.com/micycle1/processing-core-4")
#set text(luma(0))
. We also still haven't figured out a clean method of preventing the enemies from overlapping.

\
= Milestones
#line(length: 60%,stroke: luma(22))
First major milestone was creating a prototype in Processing to show the library's capabilities. Then our second milestone was getting all the functions of the game working together such as the player getting hit by enemies and being able to reach the next level.