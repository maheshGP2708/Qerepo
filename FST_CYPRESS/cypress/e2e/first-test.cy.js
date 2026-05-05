//describe the test suite
describe('My First Test', () => {
    //it defines title 
    it('visits the page', () => {
        //to open the page
        cy.visit('http://localhost:3000/')
        //toverify the correct page 
        cy.contains("Todo List")
    })
    it('check the input', () => {
    cy.visit('http://localhost:3000/')
    //to click on placeholder
    cy.get('[data-cy="todo-input"]').should('be.visible')
    //check add button is visible
    cy.get('[data-cy="add-button"]').should('be.visible')
    //click on the  to-do input
    cy.get('[data-cy="todo-input"]').click
    
  })

})