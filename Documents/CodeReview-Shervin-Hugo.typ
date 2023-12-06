#set text(size: 18pt) 
= Assignment 4
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian
#set text(size: 14pt,fill: luma(2))
#line(length: 100%,stroke: luma(22))

#set text(size: 12pt)
= Smells
#line(length: 60%,stroke: luma(22))

== 1 - Lack of documentation
```Java
    private void increasetrail(){
        trailLength++;
        int tempx[] = new int[trailLength];
        int tempy[] = new int[trailLength];
        System.arraycopy(xpos, 0, tempx, 0, xpos.length);
        System.arraycopy(ypos, 0, tempy, 0, ypos.length);
        tempx[trailLength-1] = -1;
        tempy[trailLength-1] = -1;
        xpos = tempx;
        ypos = tempy;
    }

```
In its previous state, it was hard to understand what each line other than trailLength++'s purpose
in increasing the trail length. To correct the smell, we added comments explaining why its structured as such
so that it'll be easier for others to know how to change it. Also tempx was changed to allocatex since temp is more associated with swapping.
```java

// the player's x and y position are an array where all the
// indices other than 0 are the trail
trailLength++; // this array's size is determined by trailLength
//the old array does not have enough memory allocated to allow an increase
// in size so we have to make new arrays to replace them
int allocateX[] = new int[trailLength];
int allocateY[] = new int[trailLength];
System.arraycopy(xpos, 0, allocateX, 0, xpos.length);
System.arraycopy(ypos, 0, allocateY, 0, ypos.length);

//The last position of the enlarged array
//must be rendered to a coordinate off screen
//because the player still hasn't yet to give room to the trail
allocateX[trailLength-1] = -1;
allocateY[trailLength-1] = -1;
//Overwrite the position arrays
xpos = allocateX;
ypos = allocateY;


```






 -  $" "" " $ make enemies not overlap 
 -  $" "" " $ diagonal movement from enemies
 -  $" "" " $ improve enemy path finding
 -  $" "" " $ improve timer 
 -  $" "" " $ break draw class into smaller classes [methods too long]
 -  $" "" " $ break makeGrid() into two classes [methods too long]
 -  $" "" " $ make position class [classes do too much]
 -  $" "" " $ TA suggestion for enemy movement: use some graph traversal
 -  $" "" " $ trailLength variable 