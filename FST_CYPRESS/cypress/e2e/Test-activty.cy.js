//describe the test suite
describe('My First Test', () => {
    //it defines title 
    beforeEach(()=>{
        cy.visit('http://localhost:3000/')
    })
    it('visits the page', () => {
        //to open the page
       
        //toverify the correct page 
        cy.contains("Todo List")
    })
//     it('check the input', () => {
//     //click on the  to-do input
//     cy.get('[data-cy="todo-input"]').type('search')
//     //click the butoom
//     cy.get('[data-cy="add-button"]').click();
//     //verify the elemt present
//     cy.get('[data-cy="todo-text"]').should('contain','search')
//     cy.get('[data-cy="todo-text"]').should('have.length',1)
    
//   })

it("marks a todo as complete",()=>{
    cy.get('[data-cy="todo-input"]').type('speed{enter}')
    //checkbox
    cy.get('[data-cy="todo-checkbox"]').check()
    //verfiyed the count
    cy.get('[data-cy="todo-count"]').should('have.length',1)
//delete the item
cy.get('[data-cy="delete-button"]').click();
//
cy.get('[data-cy="empty-state"]');

})



})