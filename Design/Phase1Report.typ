

#set text(size: 16pt)
= Phase 1
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian \
Chris Gutwin, Sam Nygard
#set text(size: 14pt,fill: luma(2))

= Overall Plan
#line(length: 40%)

You are a little flame in a cave trying to make your way out. You need to collect coal in order to burn brighter and escape. 
Watch out for puddles and the water monsters that want too snuff you out. 


Our plan in order to complete this project is to keep on with each phase and communicated using discord.
Which will work out to be a increamental Method/scrums.
When each phase of the project is released we will meet, and discuss the plan of how to complete the current phase of the project.
While staying in communication with eachother in order to stay on track.

The overall plan, requirements giving by the different phases aside, would have these basic steps 

- First we’ll create a Java framework for making the game \
- Prototype game using simple colors \
- Polish / create assets \


Our game is a 2D maze game on a grid system with multiple levels.
You will control a character that lights the tile on fire behind them for a set amount of ticks.
To complete the level you must collect enough coal to burn down a door.
Collecting the coal also incease the amount of ticks the trail of fire stays.
Collecting the coal also increase your score.
Finishing a level increases your score.
Stepping on a puddle decreases your score.
If your score reaches zero the game is over.
Collecting Gasoline creates an explosion that defeates enemies.
Enemies spawn on the map and chase you, if you get caught buy the enemies your the game is over.



#pagebreak()



= Uses Cases
#line(length: 40%)
#set text(size: 9pt,fill: luma(2))

#let e = $space space$

#table(columns: (auto), stroke: none,
[\
#line()
\
  *Use Case:* #e Pick up coal
\ *Primary Actor:* #e Player
\ *Goal in Context:* #e Item for increasing the player's  fire trail and opening the door to next level
\ *Preconditions:* #e Player must be alive
\ *Trigger:* #e Player steps on tile with coal
\ *Scenario:* #e Player sees coal, steps on it. Finds next piece of coal (till collecting them all), then goes to door, proceeds to next level
\ *Exceptions:* #e None
\ *Priority:* #e Essential, needed for progression
\ *When available:* #e On instances that haven't been stepped on
\ *Frequency of Use:* Might depend on level, maybe 4-10 tiles per level 
\ *Channel to Actor:* #e Game's grid
\ *Secondary Actors:* #e Next level entrance
\ *Open issues:* #e Can enemies step on a tile with coal?

],

[\
#line()
\
  *Use Case:* #e Initiate Next Level
\ *Primary Actor:* #e Player
\ *Goal in Context:* #e Player is trying to progress to next level
\ *Preconditions:* #e Having collected all pieces of coal in the level and is alive
\ *Trigger:* #e Stepping on the door activation tile
\ *Scenario:* #e Player finishes main goal and steps on the door activation tile to go to next level
\ *Exceptions:* #e None
\ *Priority:* #e Essential, needed for progression
\ *When available:* #e Every level until completion
\ *Frequency of Use:* #e Once per level
\ *Channel to Actor:* #e Door activation tile
\ *Secondary Actors:* #e All level entities in memory
\ *Open issues:* #e None that we are currently aware of
],

[
\
#line()
\
  *Use Case:* #e Burn enemies
\ *Primary Actor:* #e Player
\ *Goal in Context:* #e Player is trying to fight back against the enemies chasing 
\ *Preconditions:* #e Player has moved (therefore placing a burn tile)
\ *Trigger:* #e Enemy steps on burn tile
\ *Scenario:* #e Enemy is chasing the player, and the player moves in such a way to deal damage to protect itself 
\ *Exceptions:* #e None
\ *Priority:* #e Non-essential, just meant to make the game more fun
\ *When available:* #e Every time player moves
\ *Frequency of Use:* #e One tile per move
\ *Channel to Actor:* #e Game's grid
\ *Secondary Actors:* #e Enemies
\ *Open issues:* #e Should it instakill enemies or would that make it too over powered?
]
)




#pagebreak()



= Mockups
#line(length: 40%)
#set align(center) 

#image("Main Menu.png",width: 70%)
#image("Example Level.png",width: 70%)
#image("Pause Menu.png",width: 70%)
#set align(left) 




#pagebreak()



= UML
#line(length: 40%)
#image("Phase1UML-1.png")

