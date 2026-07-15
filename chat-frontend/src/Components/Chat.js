import React, { useEffect, useState, useRef } from "react";
import SockJS from "sockjs-client";
import { Client } from "@stomp/stompjs";
import Sidebar from "./Sidebar";


export default function Chat({ username }) {


  const [message, setMessage] = useState("");
  const [receiver, setReceiver] = useState("");
  const [chat, setChat] = useState([]);


  const stompClientRef = useRef(null);
  const connectingRef = useRef(false);

  const chatEndRef = useRef(null);



  // ==========================
  // WebSocket Connection
  // ==========================

  useEffect(() => {


    if(connectingRef.current){
      return;
    }


    const token = localStorage.getItem("token");


    if(!token){

      console.log("❌ JWT missing");
      return;

    }


    connectingRef.current = true;



    const client = new Client({


      webSocketFactory:()=> 
        new SockJS(
          "http://localhost:8080/chat"
        ),



      connectHeaders:{

        Authorization:
        `Bearer ${token}`

      },



      onConnect:()=>{


        console.log(
          "✅ WebSocket Connected"
        );



        client.subscribe(

          "/user/queue/messages",

          (msg)=>{


            const body =
            JSON.parse(msg.body);



            console.log(
              "NEW MESSAGE",
              body
            );



            // show only current chat messages

            if(
              body.sender === receiver ||
              body.receiver === receiver
            ){

              setChat(prev=>[
                ...prev,
                body
              ]);

            }


          }

        );


      },



      onStompError:(frame)=>{

        console.log(
          "STOMP ERROR",
          frame
        );

      }


    });



    stompClientRef.current = client;


    client.activate();



    return ()=>{


      connectingRef.current=false;


      client.deactivate();


      stompClientRef.current=null;


    };


  },[username, receiver]);





  // ==========================
  // Select User From Sidebar
  // ==========================


  const selectUser = async(selectedUser)=>{


    const selectedUsername =
      selectedUser.username;



    setReceiver(selectedUsername);



    try{


      const response =
      await fetch(
        `http://localhost:8080/messages/${username}/${selectedUsername}`
      );



      const history =
      await response.json();



      console.log(
        "CHAT HISTORY",
        history
      );



      setChat(history);



    }
    catch(error){


      console.log(
        "History error",
        error
      );


    }


  };







  // ==========================
  // Send Message
  // ==========================


  const sendMessage = ()=>{


    const client =
    stompClientRef.current;



    if(
      client &&
      client.connected &&
      message.trim() &&
      receiver
    ){


      client.publish({


        destination:
        "/app/sendMessage",



        body:JSON.stringify({


          receiver:receiver,


          content:message


        })


      });



      setMessage("");

    }
    else{


      console.log(
        "❌ Select user first"
      );


    }


  };







  // ==========================
  // Auto Scroll
  // ==========================


  useEffect(()=>{


    chatEndRef.current?.scrollIntoView({

      behavior:"smooth"

    });


  },[chat]);








return (

<div style={styles.container}>


    {/* SIDEBAR */}

    <Sidebar

        username={username}

        onSelectUser={selectUser}

    />






    {/* CHAT AREA */}


    <div style={styles.chatContainer}>


        <div style={styles.header}>


            💬 Chat with {receiver || "Select user"}


        </div>





        <div style={styles.messages}>


        {
          chat.map((m,index)=>(


            <div

            key={index}


            style={{

                ...styles.message,


                alignSelf:

                m.sender === username

                ?

                "flex-end"

                :

                "flex-start",



                background:

                m.sender === username

                ?

                "#dcf8c6"

                :

                "white"


            }}


            >



            <b>
                {m.sender}
            </b>



            <div>

                {m.content}

            </div>




            {
            m.timestamp &&
            <small

            style={{

                display:"block",

                textAlign:"right",

                fontSize:"11px",

                color:"gray"

            }}

            >

            {
              new Date(
                m.timestamp
              )
              .toLocaleTimeString([],{

                hour:"2-digit",

                minute:"2-digit"

              })
            }


            </small>
            }



            </div>


          ))
        }




        <div ref={chatEndRef}/>


        </div>









        <div style={styles.inputBox}>


        <input

        style={styles.input}


        value={message}


        disabled={!receiver}


        placeholder={
            receiver
            ?
            "Type message..."
            :
            "Select user first"
        }


        onChange={
            e=>setMessage(e.target.value)
        }


        />




        <button

        style={styles.sendButton}


        onClick={sendMessage}


        >

        Send


        </button>



        </div>





    </div>



</div>


);


}









const styles={


container:{


display:"flex",

height:"100vh",

background:"#ece5dd"


},




chatContainer:{


width:"80%",


display:"flex",

flexDirection:"column"


},




header:{


background:"#075e54",

color:"white",

padding:"15px",

fontSize:"18px"


},




messages:{


flex:1,

padding:"10px",

overflowY:"auto",

display:"flex",

flexDirection:"column"


},




message:{


padding:"10px",

borderRadius:"10px",

marginBottom:"10px",

maxWidth:"60%"


},




inputBox:{


display:"flex",

padding:"10px",

background:"#f0f0f0"


},




input:{


flex:1,

padding:"10px",

borderRadius:"5px",

border:"1px solid #ccc"


},




sendButton:{


marginLeft:"10px",

padding:"10px 20px",

background:"#25d366",

border:"none",

borderRadius:"5px",

cursor:"pointer"


}



};