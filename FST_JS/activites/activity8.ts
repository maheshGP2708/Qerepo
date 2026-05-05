//Dictionary lookup

//create an enum of roles

enum UserRole {
    Admin ="ADMIN",
    Editor="EDITOR",
    Subscriber = "SUBSCRIBER"
}

//Create a record to map roles to descriptions
const RoleDescription: Record<UserRole,string>={
    [UserRole.Admin]:"Full ACCESS to System",
    [UserRole.Editor]:"can edit and publish",
    [UserRole.Subscriber]:"can read and commet"
}

const getRoleDesc=(role:UserRole)=>{
    return RoleDescription[role];
}
export{UserRole,getRoleDesc}