import React, { useEffect, useState } from "react";


export default function Sidebar({ username, onSelectUser }) {


    const [users, setUsers] = useState([]);


    useEffect(() => {

        const token = localStorage.getItem("token");

       fetch("http://localhost:8080/users", {

        headers:{
            Authorization:`Bearer ${token}`
        }

    })
        .then(res=>{

        console.log("USER API STATUS =",res.status);

        return res.json();

    })
        .then(data => {
   
             console.log(
            "USERS FROM BACKEND =",
            data
        );

            const otherUsers = data.filter(
                user => user.username !== username
            );


            setUsers(otherUsers);


        })
        .catch(err => {

            console.log("Users loading error", err);

        });


    }, [username]);



    return (

        <div style={styles.sidebar}>


            <h3>
                👤 {username}
            </h3>


            <hr/>





            {
                users.map((user,index)=>(


                    <div

                    key={index}

                    style={styles.user}

                    onClick={() =>
                        onSelectUser(user)
                    }

                    >
                       <span>
                            {
                                user.status === "ONLINE"
                                ?
                                "🟢"
                                :
                                "⚪"
                            }
                        </span>

                        &nbsp;
                        {user.username}

                    </div>


                ))
            }



        </div>

    );

}



const styles={


sidebar:{


width:"200px",


background:"#075e54",


color:"white",


padding:"15px",
overflowY:"auto"

},


user:{

    padding:"12px",

    marginBottom:"8px",

    background:"#128c7e",

    borderRadius:"5px",

    cursor:"pointer",

    display:"flex",

    alignItems:"center"

}


};