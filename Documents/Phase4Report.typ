#set text(size: 18pt) 
= Phase 4 Report
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian,
Chris Gutwin, Sam Nygard
#set text(size: 14pt,fill: luma(2))
#line(length: 100%,stroke: luma(22))


= The Game
#line(length: 60%,stroke: luma(22))

#set text(size: 10pt)
== Game Overview

#line(length: 100%,stroke: luma(22))
Our game, Anti-fireman fireman is a pac-man-like, scored-based maze game developed using the processing library. The game's objective is to collect as many points as possible while avoiding the enemies that chase the player. The player controls the fireman, a small ball of fire as they traverse randomly generated mazes while collecting points. Each maze contains a unique layout of obstacles, rewards, punishments, and enemies that chase the player. The game ends if the player’s score falls below zero, or if the player touches the enemy. After losing, the player is shown their score and gets to choose if they want to play again. 

#set text(size: 10pt)
== Changes in Design

#line(length: 100%,stroke: luma(22))
While the overall game design has not changed from our original plan in phase 1, the software design greatly differs from our initial idea. The UML diagram designed in Phase 1 was created with the abstract factory design method in mind. This plan was somewhat implemented for the halfway deadline of Phase 2 using the JFrame library. However, after switching to the processing library for loading the textures of our game, we implemented a much simpler software design based on a grid of characters for our map.

Although the overall implementation of our game does not follow the design patterns discussed in class, this can be justified by the efficiency of our code. In total, our game was implemented in less than 2000 lines of code. To abstract our simple yet effective program would have added unnecessary complexity to the software design of our game. The one exception to this notion is the rewards package. Because the behavior of the general rewards, bonus rewards, and punishments was almost identical, it made sense to use the factory method to implement those elements of the game.

#set text(size: 10pt)
== Lessons Learned

#line(length: 100%,stroke: luma(22))
Throughout this term-long project, we’ve learned many valuable skills applicable to future software engineering jobs. In Phase 1, we learned the importance of communication and planning in software development. Next, in Phase 2, we experienced the value of good design while implementing the game. Finally, in Phase 3, we got experience in testing and bug fixing. In essence, this term-long project has been a crucible for acquiring and honing skills that extend beyond the confines of the classroom, preparing us for the multifaceted challenges and opportunities that await in the dynamic realm of software engineering. The adept application of design patterns, the iterative refinement fostered by code review, and the meticulous dedication to testing have collectively shaped us into proficient and adaptable software engineers, poised to contribute meaningfully to the ever-evolving field.


#pagebreak()

\
= Tutorial
#line(length: 60%,stroke: luma(22))

#set text(size: 10pt)
== Start

#figure(image("Startmenu.png",height: 25%), caption: "When opening the executable you are greeted to a start menu
Game starts immediately after pressing 1")

#figure(image("Pausemenu.png",height: 25%), caption: "Pressing P pauses game and shows controls")



== Goal
#figure(image("NextLevel.png",height: 25%), caption: "The goal of each level is to maximize your score and collect all the coal (see figure 1) until the next level exit appears")




== Features
#figure(image("Enemy.png",height: 25%), caption: "If an enemy touches the player it instantly ends the game")


#figure(image("Puddle.png",height: 25%), caption: "Puddles decrease score, if score goes below the game ends")

#figure(image("Supercoal.png",height: 25%), caption: "Super coal increases score by 50 instead of 10")


#figure(image("Trail.png",height: 25%), caption: "Collecting coal increases the fire trail length of the player which can damage enemies")