tellraw @s {"text":"====================","color":"gold"}

tellraw @s {"text":"SURVIVOR STATUS","color":"yellow","bold":true}

execute if score @s uhap_rank matches 1 run tellraw @s {"text":"Rank: Novice","color":"gold"}
execute if score @s uhap_rank matches 2 run tellraw @s {"text":"Rank: Apprentice","color":"gold"}
execute if score @s uhap_rank matches 3 run tellraw @s {"text":"Rank: Experienced","color":"gold"}
execute if score @s uhap_rank matches 4 run tellraw @s {"text":"Rank: Veteran","color":"gold"}
execute if score @s uhap_rank matches 5 run tellraw @s {"text":"Rank: Expert","color":"gold"}
execute if score @s uhap_rank matches 6 run tellraw @s {"text":"Rank: Master","color":"gold"}
execute if score @s uhap_rank matches 7 run tellraw @s {"text":"Rank: Legendary Survivor","color":"gold"}

execute if score @s uhap_path matches 1 run tellraw @s {"text":"Path: Warrior","color":"green"}
execute if score @s uhap_path matches 2 run tellraw @s {"text":"Path: Miner","color":"green"}
execute if score @s uhap_path matches 3 run tellraw @s {"text":"Path: Farmer","color":"green"}
execute if score @s uhap_path matches 4 run tellraw @s {"text":"Path: Explorer","color":"green"}
execute if score @s uhap_path matches 5 run tellraw @s {"text":"Path: Trader","color":"green"}

tellraw @s [{"text":"Advancements: ","color":"aqua"},{"score":{"name":"@s","objective":"uhap_advancements"}},{"text":"/150","color":"aqua"}]

execute if score @s uhap_rank matches 1 run tellraw @s {"text":"Next Rank: Apprentice","color":"yellow"}
execute if score @s uhap_rank matches 2 run tellraw @s {"text":"Next Rank: Experienced","color":"yellow"}
execute if score @s uhap_rank matches 3 run tellraw @s {"text":"Next Rank: Veteran","color":"yellow"}
execute if score @s uhap_rank matches 4 run tellraw @s {"text":"Next Rank: Expert","color":"yellow"}
execute if score @s uhap_rank matches 5 run tellraw @s {"text":"Next Rank: Master","color":"yellow"}
execute if score @s uhap_rank matches 6 run tellraw @s {"text":"Next Rank: Legendary Survivor","color":"yellow"}

tellraw @s {"text":"====================","color":"gold"}