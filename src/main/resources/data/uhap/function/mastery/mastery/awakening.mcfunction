scoreboard players set @s awakening_done 1

title @s title {"text":"THE SURVIVOR AWAKENS","color":"gold"}

title @s subtitle {"text":"You have mastered every path.","color":"yellow"}

tellraw @s {"text":"New opportunities have appeared.","color":"gold"}

playsound minecraft:ui.toast.challenge_complete master @s

advancement grant @s only uhap:ultimate_survivor_root

advancement grant @s only uhap:the_survivor_awakens

advancement grant @s only uhap:a_new_journey_begins