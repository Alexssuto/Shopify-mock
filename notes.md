add gift cards to store 

Merchant can issue a gift card with a starting balance 

Customer can gift 

giftCard -> Class 
bool state -> active
           -> Disabled 
edge case -> Long amount (in cents)
          -> Integer ID 
          -> cant be negative 

Merchant -> Issue gift card with balance 
         -> Disable giftcards 

edge case -> Cant isssue negative balance 0 <= balance 
          -> Disable a giftcard, he cant disable doesnt exist
          ->  


Customer -> can pay with gift card partially/full

edge case -> not enough funds = different payment methods  
          -> return remainder to the user(amount owed)
          -> return card balance 
          -> 0 balance card = error > illegal state exception 
          -> low balance = partial 
          -> if state = disabled, cards 

